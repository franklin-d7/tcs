/**
 * Domain validation rules for the Account aggregate.
 * Pure functions — zero framework dependencies.
 * Each function returns null when valid, or an error message string when invalid.
 */

export function validateAccountNumber(value: string): string | null {
    if (!value || value.trim().length === 0) return 'Account number is required';
    if (/[^a-zA-Z0-9]/.test(value)) return 'Account number must be alphanumeric (no spaces or special characters)';
    return null;
}

export function validateInitialBalance(value: number | null | undefined): string | null {
    if (value === null || value === undefined) return 'Initial balance is required';
    if (isNaN(value as number)) return 'Initial balance must be a valid number';
    if ((value as number) < 0) return 'Initial balance cannot be negative';
    return null;
}

export function validateAccountClient(value: string): string | null {
    if (!value || value.trim().length === 0) return 'Client is required';
    return null;
}
