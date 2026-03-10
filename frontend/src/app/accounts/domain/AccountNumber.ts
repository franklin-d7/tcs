export class AccountNumber {
    constructor(readonly value: string) {
        if (!value || value.trim().length === 0) {
            throw new Error('AccountNumber cannot be empty');
        }
    }

    equals(other: AccountNumber): boolean {
        return this.value === other.value;
    }

    toString(): string {
        return this.value;
    }
}
