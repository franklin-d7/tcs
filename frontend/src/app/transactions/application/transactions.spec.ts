import { of, throwError } from 'rxjs';
import { GetAllTransactions } from './GetAllTransactions';
import { CreateTransaction } from './CreateTransaction';
import { TransactionRepository } from '../domain/TransactionRepository';
import { Transaction } from '../domain/Transaction';

const mockTransaction: Transaction = {
    id: 'uuid-1',
    date: '2022-02-10T00:00:00',
    transactionType: 'Credito',
    amount: 600,
    balance: 700,
    accountNumber: '225487',
};

const mockRepository: jest.Mocked<TransactionRepository> = {
    getAll: jest.fn(),
    save: jest.fn(),
};

describe('GetAllTransactions', () => {
    it('should return all transactions', (done) => {
        mockRepository.getAll.mockReturnValue(of([mockTransaction]));
        const useCase = new GetAllTransactions(mockRepository as any);

        useCase.execute().subscribe((txs) => {
            expect(txs).toHaveLength(1);
            expect(txs[0].accountNumber).toBe('225487');
            expect(txs[0].amount).toBe(600);
            done();
        });
    });
});

describe('CreateTransaction', () => {
    it('should create a deposit transaction', (done) => {
        mockRepository.save.mockReturnValue(of(mockTransaction));
        const useCase = new CreateTransaction(mockRepository as any);

        useCase.execute({ accountNumber: '225487', amount: 600 }).subscribe((tx) => {
            expect(mockRepository.save).toHaveBeenCalledWith({ accountNumber: '225487', amount: 600 });
            expect(tx.amount).toBe(600);
            done();
        });
    });

    it('should propagate error when balance is insufficient', (done) => {
        const error = { error: { error: 'Saldo no disponible para la cuenta <495878>' } };
        mockRepository.save.mockReturnValue(throwError(() => error));
        const useCase = new CreateTransaction(mockRepository as any);

        useCase.execute({ accountNumber: '495878', amount: -100 }).subscribe({
            next: () => fail('expected error'),
            error: (err) => {
                expect(err.error.error).toContain('Saldo no disponible');
                done();
            },
        });
    });
});
