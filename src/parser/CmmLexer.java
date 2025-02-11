// Generated from C:/Users/UO282276/Documents/DLP Project/src/parser/Cmm.g4 by ANTLR 4.13.2
package parser;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class CmmLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		REAL_CONSTANT=1, INT_CONSTANT=2, ID=3, CHAR_CONSTANT=4, SKIPPABLE=5, COMMENT=6;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"REAL_CONSTANT", "INT_CONSTANT", "ID", "CHAR_CONSTANT", "SKIPPABLE", 
			"COMMENT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "REAL_CONSTANT", "INT_CONSTANT", "ID", "CHAR_CONSTANT", "SKIPPABLE", 
			"COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public CmmLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Cmm.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0006\u008e\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0001\u0000\u0004\u0000\u000f"+
		"\b\u0000\u000b\u0000\f\u0000\u0010\u0001\u0000\u0001\u0000\u0005\u0000"+
		"\u0015\b\u0000\n\u0000\f\u0000\u0018\t\u0000\u0001\u0000\u0001\u0000\u0003"+
		"\u0000\u001c\b\u0000\u0001\u0000\u0004\u0000\u001f\b\u0000\u000b\u0000"+
		"\f\u0000 \u0003\u0000#\b\u0000\u0001\u0000\u0005\u0000&\b\u0000\n\u0000"+
		"\f\u0000)\t\u0000\u0001\u0000\u0001\u0000\u0004\u0000-\b\u0000\u000b\u0000"+
		"\f\u0000.\u0001\u0000\u0001\u0000\u0003\u00003\b\u0000\u0001\u0000\u0004"+
		"\u00006\b\u0000\u000b\u0000\f\u00007\u0003\u0000:\b\u0000\u0001\u0000"+
		"\u0004\u0000=\b\u0000\u000b\u0000\f\u0000>\u0001\u0000\u0001\u0000\u0003"+
		"\u0000C\b\u0000\u0001\u0000\u0004\u0000F\b\u0000\u000b\u0000\f\u0000G"+
		"\u0003\u0000J\b\u0000\u0001\u0001\u0001\u0001\u0004\u0001N\b\u0001\u000b"+
		"\u0001\f\u0001O\u0003\u0001R\b\u0001\u0001\u0002\u0001\u0002\u0005\u0002"+
		"V\b\u0002\n\u0002\f\u0002Y\t\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0004\u0003a\b\u0003\u000b\u0003"+
		"\f\u0003b\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003n\b\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0005\u0005x\b\u0005\n\u0005\f\u0005{\t\u0005"+
		"\u0001\u0005\u0003\u0005~\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0005\u0005\u0084\b\u0005\n\u0005\f\u0005\u0087\t\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005\u008b\b\u0005\u0001\u0005\u0001\u0005\u0002"+
		"y\u0085\u0000\u0006\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t"+
		"\u0005\u000b\u0006\u0001\u0000\b\u0001\u000009\u0002\u0000EEee\u0002\u0000"+
		"++--\u0001\u000019\u0003\u0000AZ__az\u0004\u000009AZ__az\u0003\u0000\t"+
		"\n\r\r  \u0002\u0001\n\n\r\r\u00a6\u0000\u0001\u0001\u0000\u0000\u0000"+
		"\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000"+
		"\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000"+
		"\u000b\u0001\u0000\u0000\u0000\u0001I\u0001\u0000\u0000\u0000\u0003Q\u0001"+
		"\u0000\u0000\u0000\u0005S\u0001\u0000\u0000\u0000\u0007m\u0001\u0000\u0000"+
		"\u0000\to\u0001\u0000\u0000\u0000\u000b\u008a\u0001\u0000\u0000\u0000"+
		"\r\u000f\u0007\u0000\u0000\u0000\u000e\r\u0001\u0000\u0000\u0000\u000f"+
		"\u0010\u0001\u0000\u0000\u0000\u0010\u000e\u0001\u0000\u0000\u0000\u0010"+
		"\u0011\u0001\u0000\u0000\u0000\u0011\u0012\u0001\u0000\u0000\u0000\u0012"+
		"\u0016\u0005.\u0000\u0000\u0013\u0015\u0007\u0000\u0000\u0000\u0014\u0013"+
		"\u0001\u0000\u0000\u0000\u0015\u0018\u0001\u0000\u0000\u0000\u0016\u0014"+
		"\u0001\u0000\u0000\u0000\u0016\u0017\u0001\u0000\u0000\u0000\u0017\"\u0001"+
		"\u0000\u0000\u0000\u0018\u0016\u0001\u0000\u0000\u0000\u0019\u001b\u0007"+
		"\u0001\u0000\u0000\u001a\u001c\u0007\u0002\u0000\u0000\u001b\u001a\u0001"+
		"\u0000\u0000\u0000\u001b\u001c\u0001\u0000\u0000\u0000\u001c\u001e\u0001"+
		"\u0000\u0000\u0000\u001d\u001f\u0007\u0000\u0000\u0000\u001e\u001d\u0001"+
		"\u0000\u0000\u0000\u001f \u0001\u0000\u0000\u0000 \u001e\u0001\u0000\u0000"+
		"\u0000 !\u0001\u0000\u0000\u0000!#\u0001\u0000\u0000\u0000\"\u0019\u0001"+
		"\u0000\u0000\u0000\"#\u0001\u0000\u0000\u0000#J\u0001\u0000\u0000\u0000"+
		"$&\u0007\u0000\u0000\u0000%$\u0001\u0000\u0000\u0000&)\u0001\u0000\u0000"+
		"\u0000\'%\u0001\u0000\u0000\u0000\'(\u0001\u0000\u0000\u0000(*\u0001\u0000"+
		"\u0000\u0000)\'\u0001\u0000\u0000\u0000*,\u0005.\u0000\u0000+-\u0007\u0000"+
		"\u0000\u0000,+\u0001\u0000\u0000\u0000-.\u0001\u0000\u0000\u0000.,\u0001"+
		"\u0000\u0000\u0000./\u0001\u0000\u0000\u0000/9\u0001\u0000\u0000\u0000"+
		"02\u0007\u0001\u0000\u000013\u0007\u0002\u0000\u000021\u0001\u0000\u0000"+
		"\u000023\u0001\u0000\u0000\u000035\u0001\u0000\u0000\u000046\u0007\u0000"+
		"\u0000\u000054\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u000075\u0001"+
		"\u0000\u0000\u000078\u0001\u0000\u0000\u00008:\u0001\u0000\u0000\u0000"+
		"90\u0001\u0000\u0000\u00009:\u0001\u0000\u0000\u0000:J\u0001\u0000\u0000"+
		"\u0000;=\u0007\u0000\u0000\u0000<;\u0001\u0000\u0000\u0000=>\u0001\u0000"+
		"\u0000\u0000><\u0001\u0000\u0000\u0000>?\u0001\u0000\u0000\u0000?@\u0001"+
		"\u0000\u0000\u0000@B\u0007\u0001\u0000\u0000AC\u0007\u0002\u0000\u0000"+
		"BA\u0001\u0000\u0000\u0000BC\u0001\u0000\u0000\u0000CE\u0001\u0000\u0000"+
		"\u0000DF\u0007\u0000\u0000\u0000ED\u0001\u0000\u0000\u0000FG\u0001\u0000"+
		"\u0000\u0000GE\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000HJ\u0001"+
		"\u0000\u0000\u0000I\u000e\u0001\u0000\u0000\u0000I\'\u0001\u0000\u0000"+
		"\u0000I<\u0001\u0000\u0000\u0000J\u0002\u0001\u0000\u0000\u0000KR\u0005"+
		"0\u0000\u0000LN\u0007\u0003\u0000\u0000ML\u0001\u0000\u0000\u0000NO\u0001"+
		"\u0000\u0000\u0000OM\u0001\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000"+
		"PR\u0001\u0000\u0000\u0000QK\u0001\u0000\u0000\u0000QM\u0001\u0000\u0000"+
		"\u0000R\u0004\u0001\u0000\u0000\u0000SW\u0007\u0004\u0000\u0000TV\u0007"+
		"\u0005\u0000\u0000UT\u0001\u0000\u0000\u0000VY\u0001\u0000\u0000\u0000"+
		"WU\u0001\u0000\u0000\u0000WX\u0001\u0000\u0000\u0000X\u0006\u0001\u0000"+
		"\u0000\u0000YW\u0001\u0000\u0000\u0000Z[\u0005\'\u0000\u0000[\\\t\u0000"+
		"\u0000\u0000\\n\u0005\'\u0000\u0000]^\u0005\'\u0000\u0000^`\u0005\\\u0000"+
		"\u0000_a\u0007\u0000\u0000\u0000`_\u0001\u0000\u0000\u0000ab\u0001\u0000"+
		"\u0000\u0000b`\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000cd\u0001"+
		"\u0000\u0000\u0000dn\u0005\'\u0000\u0000ef\u0005\'\u0000\u0000fg\u0005"+
		"\\\u0000\u0000gh\u0005n\u0000\u0000hn\u0005\'\u0000\u0000ij\u0005\'\u0000"+
		"\u0000jk\u0005\\\u0000\u0000kl\u0005t\u0000\u0000ln\u0005\'\u0000\u0000"+
		"mZ\u0001\u0000\u0000\u0000m]\u0001\u0000\u0000\u0000me\u0001\u0000\u0000"+
		"\u0000mi\u0001\u0000\u0000\u0000n\b\u0001\u0000\u0000\u0000op\u0007\u0006"+
		"\u0000\u0000pq\u0001\u0000\u0000\u0000qr\u0006\u0004\u0000\u0000r\n\u0001"+
		"\u0000\u0000\u0000st\u0005/\u0000\u0000tu\u0005/\u0000\u0000uy\u0001\u0000"+
		"\u0000\u0000vx\t\u0000\u0000\u0000wv\u0001\u0000\u0000\u0000x{\u0001\u0000"+
		"\u0000\u0000yz\u0001\u0000\u0000\u0000yw\u0001\u0000\u0000\u0000z}\u0001"+
		"\u0000\u0000\u0000{y\u0001\u0000\u0000\u0000|~\u0007\u0007\u0000\u0000"+
		"}|\u0001\u0000\u0000\u0000~\u008b\u0001\u0000\u0000\u0000\u007f\u0080"+
		"\u0005/\u0000\u0000\u0080\u0081\u0005*\u0000\u0000\u0081\u0085\u0001\u0000"+
		"\u0000\u0000\u0082\u0084\t\u0000\u0000\u0000\u0083\u0082\u0001\u0000\u0000"+
		"\u0000\u0084\u0087\u0001\u0000\u0000\u0000\u0085\u0086\u0001\u0000\u0000"+
		"\u0000\u0085\u0083\u0001\u0000\u0000\u0000\u0086\u0088\u0001\u0000\u0000"+
		"\u0000\u0087\u0085\u0001\u0000\u0000\u0000\u0088\u0089\u0005*\u0000\u0000"+
		"\u0089\u008b\u0005/\u0000\u0000\u008as\u0001\u0000\u0000\u0000\u008a\u007f"+
		"\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c\u008d"+
		"\u0006\u0005\u0000\u0000\u008d\f\u0001\u0000\u0000\u0000\u0018\u0000\u0010"+
		"\u0016\u001b \"\'.279>BGIOQWbmy}\u0085\u008a\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}