/** @type {import('ts-jest').JestConfigWithTsJest} */
module.exports = {
  preset: 'ts-jest',
  testEnvironment: 'node',
  moduleFileExtensions: ['ts', 'js', 'mjs'],
  testMatch: ['**/*.spec.ts'],
  transform: {
    '^.+\\.ts$': ['ts-jest', { tsconfig: 'tsconfig.spec.json', useESM: false }],
  },
  moduleNameMapper: {
    '^@angular/(.*)$': '<rootDir>/src/__mocks__/angular.mock.ts',
    '^rxjs$': '<rootDir>/node_modules/rxjs/dist/cjs/index.js',
    '^rxjs/(.*)$': '<rootDir>/node_modules/rxjs/dist/cjs/$1',
    '^.*/environments/environment(\\.prod)?$': '<rootDir>/src/__mocks__/environment.mock.ts',
  },
};
