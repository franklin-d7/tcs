export class ClientId {
    constructor(readonly value: string) {
        if (!value || value.trim().length === 0) {
            throw new Error('ClientId cannot be empty');
        }
    }

    equals(other: ClientId): boolean {
        return this.value === other.value;
    }

    toString(): string {
        return this.value;
    }
}
