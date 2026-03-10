import { of } from 'rxjs';
import { GetAllClients } from './GetAllClients';
import { CreateClient } from './CreateClient';
import { ClientRepository } from '../domain/ClientRepository';
import { Client } from '../domain/Client';

const mockClient: Client = {
  clientId: '1',
  name: 'Jose Lema',
  gender: 'M',
  age: 30,
  address: 'Otavalo sn y principal',
  phone: '098254785',
  password: '1234',
  active: true,
};

const mockRepository: jest.Mocked<ClientRepository> = {
  getAll: jest.fn(),
  getById: jest.fn(),
  save: jest.fn(),
  update: jest.fn(),
  delete: jest.fn(),
};

describe('GetAllClients', () => {
  it('should return list of clients from repository', (done) => {
    mockRepository.getAll.mockReturnValue(of([mockClient]));
    const useCase = new GetAllClients(mockRepository as any);

    useCase.execute().subscribe((clients) => {
      expect(clients).toHaveLength(1);
      expect(clients[0].name).toBe('Jose Lema');
      done();
    });
  });

  it('should return empty list when no clients exist', (done) => {
    mockRepository.getAll.mockReturnValue(of([]));
    const useCase = new GetAllClients(mockRepository as any);

    useCase.execute().subscribe((clients) => {
      expect(clients).toHaveLength(0);
      done();
    });
  });
});

describe('CreateClient', () => {
  it('should save client', (done) => {
    mockRepository.save.mockReturnValue(of(mockClient));
    const useCase = new CreateClient(mockRepository as any);

    useCase.execute(mockClient).subscribe(() => {
      expect(mockRepository.save).toHaveBeenCalledWith(
        expect.objectContaining({
          clientId: '1',
          name: 'Jose Lema',
        })
      );
      done();
    });
  });
});
