package MJ;

public class Token
{
    public int kind;
    public int line;
    public int col;
    public String val;
    public int numVal;

    static final int
            //--- error token
            none = 0,
            //--- token classes
            ident = 1, number = 2, charCon = 3,
            //--- operators and special characters
            plus = 4, minus = 5, times = 6, slash = 7, rem = 8,
            eql = 9, neq = 10, lss = 11, leq = 12, gtr = 13,
            geq = 14, and = 15, or = 16, assign = 17, pplus = 18,
            mminus = 19, semicolon = 20, comma = 21, period = 22, lpar = 23,
            rpar = 24, lbrack = 25, rbrack = 26, lbrace = 27, rbrace = 28,
            //--- keywords
            break_ = 29, class_ = 30, else_ = 31, final_ = 32, if_ = 33,
            new_ = 34, print_ = 35, program_ = 36, read_ = 37, return_ = 38,
            void_ = 39, while_ = 40,
            //--- end of file token
            eof = 41;

    @Override
    public String toString()
    {
        return "Token{kind=" + kind + ", line=" + line + ", col=" + col +
                (val != null ? ", val='" + val + "'" : "") +
                (kind == number || kind == charCon ? ", numVal=" + numVal : "") + "}";
    }
}
