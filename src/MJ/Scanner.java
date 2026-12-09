package MJ;

import java.io.IOException;
import java.io.Reader;

public class Scanner
{
    private static final char eofch = '\u0080';

    private static Reader reader;
    private static int currentLine;
    private static int currentCol;
    private static char currentChar;
    private static final String[] keyWord = {
            "break", "class", "else", "final",
            "if", "new", "print", "program",
            "read", "return", "void", "while"
    };

    public static void init(Reader r)
    {
        reader = r;
        currentLine = 1;
        currentCol = 0;
        nextChar();
    }

    private static void nextChar()
    {
        try
        {
            int c = reader.read();

            if (c == -1)
                currentChar = eofch;
            else
            {
                currentChar = (char) c;
                currentCol++;

                if (currentChar == '\n')
                {
                    currentLine++;
                    currentCol = 0;
                }
            }
        }
        catch (IOException e)
        {
            currentChar = eofch;
        }
    }

    public static Token next()
    {
        while (
                currentChar == ' ' || currentChar == '\r' ||
                        currentChar == '\n' || currentChar == '\t'
        )
            nextChar();

        Token token = new Token();
        token.line = currentLine;
        token.col = currentCol;
        StringBuilder val = new StringBuilder();

        if (currentChar == eofch)
        {
            token.kind = Token.eof;
            return token;
        }

        else if (
                (currentChar >= 'A' && currentChar <= 'Z') ||
                        (currentChar >= 'a' && currentChar <= 'z')
        )
        {
            do {
                val.append(currentChar);
                nextChar();
            }
            while (
                    (currentChar >= 'A' && currentChar <= 'Z') ||
                            (currentChar >= 'a' && currentChar <= 'z') ||
                            (currentChar >= '0' && currentChar <= '9') ||
                            currentChar == '_'
            );

            token.val = val.toString();
            token.kind = Token.ident;
            for (int i = 0; i < keyWord.length; i++)
            {
                if (keyWord[i].equals(token.val))
                {
                    token.kind = Token.break_ + i;
                    break;
                }
            }
            return token;
        }

        else if (currentChar >= '0' && currentChar <= '9')
        {
            do {
                val.append(currentChar);
                nextChar();
            }
            while (currentChar >= '0' && currentChar <= '9');

            token.val = val.toString();
            token.kind = Token.number;
            try
            {
                token.numVal = Integer.parseInt(token.val);
            }
            catch (NumberFormatException e)
            {
                token.kind = Token.none;
            }
            return token;
        }

        else if (currentChar == '\'')
        {
            nextChar();
            boolean valid = true;

            if (currentChar == '\'' || currentChar == '\n' || currentChar == '\r' || currentChar == eofch)
            {
                valid = false;
                if (currentChar == '\'') nextChar();
            }
            else if (currentChar == '\\')
            {
                nextChar();
                if (currentChar == 'n')      { token.numVal = '\n'; val.append("\\n"); nextChar(); }
                else if (currentChar == 'r') { token.numVal = '\r'; val.append("\\r"); nextChar(); }
                else if (currentChar == 't') { token.numVal = '\t'; val.append("\\t"); nextChar(); }
                else
                {
                    valid = false;
                    if (currentChar != '\n' && currentChar != eofch) nextChar();
                }

                if (valid && currentChar == '\'')
                {
                    token.kind = Token.charCon;
                    nextChar();
                }
                else
                {
                    token.kind = Token.none;
                    if (currentChar == '\'') nextChar();
                }
            }
            else
            {
                token.numVal = currentChar;
                val.append(currentChar);
                nextChar();

                if (currentChar == '\'')
                {
                    token.kind = Token.charCon;
                    nextChar();
                }
                else
                {
                    token.kind = Token.none;
                }
            }

            if (!valid) token.kind = Token.none;
        }

        else if (currentChar == '/')
        {
            nextChar();
            if (currentChar == '/')
            {
                while (currentChar != '\n' && currentChar != eofch)
                    nextChar();
                return next();
            }
            else
            {
                val.append('/');
                token.kind = Token.slash;
            }
        }

        else if (currentChar == '+')
        {
            val.append('+');
            nextChar();
            if (currentChar == '+') { val.append('+'); token.kind = Token.pplus; nextChar(); }
            else token.kind = Token.plus;
        }

        else if (currentChar == '-')
        {
            val.append('-');
            nextChar();
            if (currentChar == '-') { val.append('-'); token.kind = Token.mminus; nextChar(); }
            else token.kind = Token.minus;
        }

        else if (currentChar == '=')
        {
            val.append('=');
            nextChar();
            if (currentChar == '=') { val.append('='); token.kind = Token.eql; nextChar(); }
            else token.kind = Token.assign;
        }

        else if (currentChar == '>')
        {
            val.append('>');
            nextChar();
            if (currentChar == '=') { val.append('='); token.kind = Token.geq; nextChar(); }
            else token.kind = Token.gtr;
        }

        else if (currentChar == '<')
        {
            val.append('<');
            nextChar();
            if (currentChar == '=') { val.append('='); token.kind = Token.leq; nextChar(); }
            else token.kind = Token.lss;
        }

        else if (currentChar == '&')
        {
            val.append('&');
            nextChar();
            if (currentChar == '&') { val.append('&'); token.kind = Token.and; nextChar(); }
            else token.kind = Token.none;
        }

        else if (currentChar == '|')
        {
            val.append('|');
            nextChar();
            if (currentChar == '|') { val.append('|'); token.kind = Token.or; nextChar(); }
            else token.kind = Token.none;
        }

        else if (currentChar == '!')
        {
            val.append('!');
            nextChar();
            if (currentChar == '=') { val.append('='); token.kind = Token.neq; nextChar(); }
            else token.kind = Token.none;
        }

        else
        {
            val.append(currentChar);
            switch (currentChar)
            {
                case '*': token.kind = Token.times;     break;
                case '%': token.kind = Token.rem;       break;
                case '(': token.kind = Token.lpar;      break;
                case ')': token.kind = Token.rpar;      break;
                case '[': token.kind = Token.lbrack;    break;
                case ']': token.kind = Token.rbrack;    break;
                case '{': token.kind = Token.lbrace;    break;
                case '}': token.kind = Token.rbrace;    break;
                case ',': token.kind = Token.comma;     break;
                case ';': token.kind = Token.semicolon; break;
                case '.': token.kind = Token.period;    break;
                default:  token.kind = Token.none;      break;
            }
            nextChar();
        }

        token.val = val.toString();
        return token;
    }
}