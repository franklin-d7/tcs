// Mock de @angular/core para tests de Jest
// Permite que los use cases con @Injectable() se puedan testear sin el framework Angular

export function Injectable(...args: any[]): any {
    return (target: any) => target;
}

export function Component(...args: any[]): any {
    return (target: any) => target;
}

export function OnInit() { }
