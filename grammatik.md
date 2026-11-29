l# Konkrete Syntax für C-Int

## Anforderungen
Whitspaces sind erlaubt, werden aber übersprungen
Zeilenkommentare: // bis zum Zeilenende und werden Übersprungen
Addition und Subtraktion verwenden 2 Integer-Operanden
Mehrfachverkettete Ausdrücke sind erlaubt
Ausdrücke dürfen geklammert sein
Nicht geklammerte Ausdrücke werden von links nach rechts gruppiert

## Grammatik
grammar Cint

programm ::= expr EOF

- expr ::= factor (OP factor)*
- factor ::= NUMBER | '(' expr ')'

- OP ::= '+'|'-'
- NUMBER ::= [0-9]+

- WS ::= [\t\n\r]+ -> skip

## Lexer-Spezifikationen (Tokens, Schlüsselwörter, Symbole)

### Tokens & Symbole
- `INT`: Nichtnegative Ganzzahlen, bestehend aus einer oder mehreren Ziffern (`0`–`9`)
- `PLUS`: Additions-Symbol `+`
- `MINUS`: Subtraktions-Symbol `-`
- `LPAREN`: Öffnende Klammer `(`
- `RPAREN`: Schließende Klammer `)`
- `EOF`: Ende der Eingabe (End of File)
### Schlüsselwörter
- In der Sprachstufe C-Int gibt es noch keine Schlüsselwörter

### Ignorierte Zeichen (werden vom Lexer Übersprungen)
- Whitespaces: Leerzeichen (' '), Tabulatoren ('\t'), Zeilenumbrüche ('\n')
- Zeilenkommentare: Beginnend mit '//' bis zum Ende der aktuellen Zeile ('\n')