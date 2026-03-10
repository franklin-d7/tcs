/**
 * Domain validation rules for the Transaction aggregate.
 * Pure functions — zero framework dependencies.
 * Each function returns null when valid, or an error message string when invalid.
 */

export function validateTransactionAmount(value: number | null | undefined): string | null {
    if (value === null || value === undefined) return 'Amount is required';
    if (isNaN(value as number)) return 'Amount must be a valid number';
    if (value === 0) return 'Amount cannot be zero';
    return null;
}

export function validateTransactionAccount(value: string): string | null {
    if (!value || value.trim().length === 0) return 'Account is required';
    return null;
}
