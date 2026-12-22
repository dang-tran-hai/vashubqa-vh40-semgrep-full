export function matches(text: string, expression: string): boolean {
  return new RegExp(expression).test(text);
}
