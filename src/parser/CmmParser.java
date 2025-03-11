// Generated from C:/Users/UO282276/Documents/DLP Project/src/parser/Cmm.g4 by ANTLR 4.13.2
package parser;


import ast.expression.*;
import ast.expression.literal.*;
import ast.type.*;
import ast.type.Void;
import ast.type.Double;
import ast.program.*;
import ast.statement.*;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class CmmParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, REAL_CONSTANT=36, INT_CONSTANT=37, 
		ID=38, CHAR_CONSTANT=39, SKIPPABLE=40, COMMENT=41;
	public static final int
		RULE_program = 0, RULE_definition = 1, RULE_returnType = 2, RULE_parameters = 3, 
		RULE_varDefinition = 4, RULE_type = 5, RULE_expression = 6, RULE_statement = 7, 
		RULE_block = 8, RULE_funcInvocation = 9, RULE_arguments = 10;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "definition", "returnType", "parameters", "varDefinition", 
			"type", "expression", "statement", "block", "funcInvocation", "arguments"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", "'{'", "'}'", "'void'", "','", "';'", "'int'", "'double'", 
			"'char'", "'struct'", "'['", "']'", "'.'", "'-'", "'!'", "'*'", "'/'", 
			"'%'", "'+'", "'>'", "'>='", "'<'", "'<='", "'!='", "'=='", "'&&'", "'||'", 
			"'='", "'write'", "'read'", "'return'", "'while'", "'if'", "'else'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			"REAL_CONSTANT", "INT_CONSTANT", "ID", "CHAR_CONSTANT", "SKIPPABLE", 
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

	@Override
	public String getGrammarFileName() { return "Cmm.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public CmmParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public Program ast;
		public List<Definition> defs = new ArrayList<>();
		public DefinitionContext definition;
		public List<DefinitionContext> definition() {
			return getRuleContexts(DefinitionContext.class);
		}
		public DefinitionContext definition(int i) {
			return getRuleContext(DefinitionContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(25); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(22);
				((ProgramContext)_localctx).definition = definition();
				_localctx.defs.addAll(((ProgramContext)_localctx).definition.ast);
				}
				}
				setState(27); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 3872L) != 0) );
			((ProgramContext)_localctx).ast =  new Program(_localctx.defs);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefinitionContext extends ParserRuleContext {
		public List<Definition> ast = new ArrayList<>();
		public List<VarDefinition> vdfs = new ArrayList<>();
		public List<Statement> stmnts = new ArrayList<>();
		public VarDefinitionContext varDefinition;
		public ReturnTypeContext rt;
		public Token ID;
		public ParametersContext p;
		public VarDefinitionContext vd;
		public StatementContext st;
		public List<VarDefinitionContext> varDefinition() {
			return getRuleContexts(VarDefinitionContext.class);
		}
		public VarDefinitionContext varDefinition(int i) {
			return getRuleContext(VarDefinitionContext.class,i);
		}
		public TerminalNode ID() { return getToken(CmmParser.ID, 0); }
		public ReturnTypeContext returnType() {
			return getRuleContext(ReturnTypeContext.class,0);
		}
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public DefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definition; }
	}

	public final DefinitionContext definition() throws RecognitionException {
		DefinitionContext _localctx = new DefinitionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_definition);
		int _la;
		try {
			setState(59);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(31);
				((DefinitionContext)_localctx).varDefinition = varDefinition();
				_localctx.ast.addAll(((DefinitionContext)_localctx).varDefinition.ast);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(34);
				((DefinitionContext)_localctx).rt = returnType();
				setState(35);
				((DefinitionContext)_localctx).ID = match(ID);
				setState(36);
				match(T__0);
				setState(37);
				((DefinitionContext)_localctx).p = parameters();
				setState(38);
				match(T__1);
				setState(39);
				match(T__2);
				setState(45);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3840L) != 0)) {
					{
					{
					setState(40);
					((DefinitionContext)_localctx).vd = varDefinition();
					_localctx.vdfs.addAll(((DefinitionContext)_localctx).vd.ast);
					}
					}
					setState(47);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(53);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1064078245890L) != 0)) {
					{
					{
					setState(48);
					((DefinitionContext)_localctx).st = statement();
					_localctx.stmnts.addAll(((DefinitionContext)_localctx).st.ast);
					}
					}
					setState(55);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(56);
				match(T__3);
				_localctx.ast.add(new FunctionDefinition(((DefinitionContext)_localctx).ID.getLine(),((DefinitionContext)_localctx).ID.getCharPositionInLine()+1,(((DefinitionContext)_localctx).ID!=null?((DefinitionContext)_localctx).ID.getText():null),_localctx.vdfs,_localctx.stmnts, new Function(((DefinitionContext)_localctx).rt.ast,new ArrayList<VarDefinition>(((DefinitionContext)_localctx).p.ast))));
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnTypeContext extends ParserRuleContext {
		public Type ast;
		public TypeContext type;
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ReturnTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnType; }
	}

	public final ReturnTypeContext returnType() throws RecognitionException {
		ReturnTypeContext _localctx = new ReturnTypeContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_returnType);
		try {
			setState(66);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__4:
				enterOuterAlt(_localctx, 1);
				{
				setState(61);
				match(T__4);
				((ReturnTypeContext)_localctx).ast =  Void.getInstance();
				}
				break;
			case T__7:
			case T__8:
			case T__9:
			case T__10:
				enterOuterAlt(_localctx, 2);
				{
				setState(63);
				((ReturnTypeContext)_localctx).type = type(0);
				((ReturnTypeContext)_localctx).ast =  ((ReturnTypeContext)_localctx).type.ast;
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametersContext extends ParserRuleContext {
		public List<VarDefinition> ast = new ArrayList<>();
		public TypeContext t1;
		public TypeContext type;
		public Token i1;
		public Token ID;
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public List<TerminalNode> ID() { return getTokens(CmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(CmmParser.ID, i);
		}
		public ParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameters; }
	}

	public final ParametersContext parameters() throws RecognitionException {
		ParametersContext _localctx = new ParametersContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_parameters);
		int _la;
		try {
			setState(82);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__1:
				enterOuterAlt(_localctx, 1);
				{
				}
				break;
			case T__7:
			case T__8:
			case T__9:
			case T__10:
				enterOuterAlt(_localctx, 2);
				{
				setState(69);
				((ParametersContext)_localctx).t1 = ((ParametersContext)_localctx).type = type(0);
				setState(70);
				((ParametersContext)_localctx).i1 = match(ID);
				_localctx.ast.add(new VarDefinition(((ParametersContext)_localctx).i1.getLine(),((ParametersContext)_localctx).i1.getCharPositionInLine()+1,(((ParametersContext)_localctx).i1!=null?((ParametersContext)_localctx).i1.getText():null),((ParametersContext)_localctx).t1.ast));
				setState(79);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__5) {
					{
					{
					setState(72);
					match(T__5);
					setState(73);
					((ParametersContext)_localctx).type = type(0);
					setState(74);
					((ParametersContext)_localctx).ID = match(ID);
					_localctx.ast.add(new VarDefinition(((ParametersContext)_localctx).i1.getLine(),((ParametersContext)_localctx).i1.getCharPositionInLine()+1,(((ParametersContext)_localctx).ID!=null?((ParametersContext)_localctx).ID.getText():null),((ParametersContext)_localctx).type.ast));
					}
					}
					setState(81);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarDefinitionContext extends ParserRuleContext {
		public List<VarDefinition> ast = new ArrayList<>();
		public TypeContext type;
		public Token i1;
		public Token op;
		public Token i2;
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> ID() { return getTokens(CmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(CmmParser.ID, i);
		}
		public VarDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDefinition; }
	}

	public final VarDefinitionContext varDefinition() throws RecognitionException {
		VarDefinitionContext _localctx = new VarDefinitionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_varDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(84);
			((VarDefinitionContext)_localctx).type = type(0);
			setState(85);
			((VarDefinitionContext)_localctx).i1 = match(ID);
			_localctx.ast.add(new VarDefinition(((VarDefinitionContext)_localctx).i1.getLine(),((VarDefinitionContext)_localctx).i1.getCharPositionInLine()+1,(((VarDefinitionContext)_localctx).i1!=null?((VarDefinitionContext)_localctx).i1.getText():null),((VarDefinitionContext)_localctx).type.ast));
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__5) {
				{
				{
				setState(87);
				((VarDefinitionContext)_localctx).op = match(T__5);
				setState(88);
				((VarDefinitionContext)_localctx).i2 = match(ID);
				_localctx.ast.add(new VarDefinition(((VarDefinitionContext)_localctx).op.getLine(),((VarDefinitionContext)_localctx).op.getCharPositionInLine()+1,(((VarDefinitionContext)_localctx).i2!=null?((VarDefinitionContext)_localctx).i2.getText():null),((VarDefinitionContext)_localctx).type.ast));
				}
				}
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(95);
			match(T__6);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public Type ast;
		public List<RecordField> rf = new ArrayList<>();
		public TypeContext t1;
		public TypeContext type;
		public Token ID;
		public Token i2;
		public Token ic;
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public List<TerminalNode> ID() { return getTokens(CmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(CmmParser.ID, i);
		}
		public TerminalNode INT_CONSTANT() { return getToken(CmmParser.INT_CONSTANT, 0); }
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
	}

	public final TypeContext type() throws RecognitionException {
		return type(0);
	}

	private TypeContext type(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		TypeContext _localctx = new TypeContext(_ctx, _parentState);
		TypeContext _prevctx = _localctx;
		int _startState = 10;
		enterRecursionRule(_localctx, 10, RULE_type, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(126);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__7:
				{
				setState(98);
				match(T__7);
				((TypeContext)_localctx).ast =  new Int();
				}
				break;
			case T__8:
				{
				setState(100);
				match(T__8);
				((TypeContext)_localctx).ast =  new Double();
				}
				break;
			case T__9:
				{
				setState(102);
				match(T__9);
				((TypeContext)_localctx).ast =  new Char();
				}
				break;
			case T__10:
				{
				setState(104);
				match(T__10);
				setState(105);
				match(T__2);
				setState(119); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(106);
					((TypeContext)_localctx).type = type(0);
					setState(107);
					((TypeContext)_localctx).ID = match(ID);
					_localctx.rf.add(new RecordField(((TypeContext)_localctx).ID.getLine(),((TypeContext)_localctx).ID.getCharPositionInLine()+1,((TypeContext)_localctx).type.ast,(((TypeContext)_localctx).ID!=null?((TypeContext)_localctx).ID.getText():null)));
					setState(114);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__5) {
						{
						{
						setState(109);
						match(T__5);
						setState(110);
						((TypeContext)_localctx).i2 = match(ID);
						_localctx.rf.add(new RecordField(((TypeContext)_localctx).ID.getLine(),((TypeContext)_localctx).ID.getCharPositionInLine()+1,((TypeContext)_localctx).type.ast,(((TypeContext)_localctx).i2!=null?((TypeContext)_localctx).i2.getText():null)));
						}
						}
						setState(116);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(117);
					match(T__6);
					}
					}
					setState(121); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 3840L) != 0) );
				setState(123);
				match(T__3);
				((TypeContext)_localctx).ast =  new Struct(_localctx.rf);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(135);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new TypeContext(_parentctx, _parentState);
					_localctx.t1 = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_type);
					setState(128);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(129);
					match(T__11);
					setState(130);
					((TypeContext)_localctx).ic = match(INT_CONSTANT);
					setState(131);
					match(T__12);
					((TypeContext)_localctx).ast =  Array.create(((TypeContext)_localctx).t1.ast,LexerHelper.lexemeToInt(((TypeContext)_localctx).ic.getText()));
					}
					} 
				}
				setState(137);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Expression ast;
		public ExpressionContext e1;
		public FuncInvocationContext funcInvocation;
		public Token op;
		public TypeContext type;
		public Token rc;
		public Token ic;
		public Token ID;
		public Token cc;
		public ExpressionContext e2;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public FuncInvocationContext funcInvocation() {
			return getRuleContext(FuncInvocationContext.class,0);
		}
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode REAL_CONSTANT() { return getToken(CmmParser.REAL_CONSTANT, 0); }
		public TerminalNode INT_CONSTANT() { return getToken(CmmParser.INT_CONSTANT, 0); }
		public TerminalNode ID() { return getToken(CmmParser.ID, 0); }
		public TerminalNode CHAR_CONSTANT() { return getToken(CmmParser.CHAR_CONSTANT, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 12;
		enterRecursionRule(_localctx, 12, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				{
				setState(139);
				match(T__0);
				setState(140);
				((ExpressionContext)_localctx).e1 = expression(0);
				setState(141);
				match(T__1);
				((ExpressionContext)_localctx).ast =  ((ExpressionContext)_localctx).e1.ast;
				}
				break;
			case 2:
				{
				setState(144);
				((ExpressionContext)_localctx).funcInvocation = funcInvocation();
				((ExpressionContext)_localctx).ast =  ((ExpressionContext)_localctx).funcInvocation.ast;
				}
				break;
			case 3:
				{
				setState(147);
				((ExpressionContext)_localctx).op = match(T__0);
				setState(148);
				((ExpressionContext)_localctx).type = type(0);
				setState(149);
				match(T__1);
				setState(150);
				((ExpressionContext)_localctx).e1 = expression(11);
				((ExpressionContext)_localctx).ast =  new Cast(((ExpressionContext)_localctx).op.getLine(),((ExpressionContext)_localctx).op.getCharPositionInLine()+1,((ExpressionContext)_localctx).type.ast,((ExpressionContext)_localctx).e1.ast);
				}
				break;
			case 4:
				{
				setState(153);
				((ExpressionContext)_localctx).op = match(T__14);
				setState(154);
				((ExpressionContext)_localctx).e1 = expression(10);
				((ExpressionContext)_localctx).ast =  new UnaryMinus(((ExpressionContext)_localctx).op.getLine(),((ExpressionContext)_localctx).op.getCharPositionInLine()+1, ((ExpressionContext)_localctx).e1.ast);
				}
				break;
			case 5:
				{
				setState(157);
				((ExpressionContext)_localctx).op = match(T__15);
				setState(158);
				((ExpressionContext)_localctx).e1 = expression(9);
				((ExpressionContext)_localctx).ast =  new Negation(((ExpressionContext)_localctx).op.getLine(),((ExpressionContext)_localctx).op.getCharPositionInLine()+1, ((ExpressionContext)_localctx).e1.ast);
				}
				break;
			case 6:
				{
				setState(161);
				((ExpressionContext)_localctx).rc = match(REAL_CONSTANT);
				((ExpressionContext)_localctx).ast =  new RealLiteral(((ExpressionContext)_localctx).rc.getLine(),((ExpressionContext)_localctx).rc.getCharPositionInLine()+1,LexerHelper.lexemeToReal(((ExpressionContext)_localctx).rc.getText()));
				}
				break;
			case 7:
				{
				setState(163);
				((ExpressionContext)_localctx).ic = match(INT_CONSTANT);
				((ExpressionContext)_localctx).ast =  new IntLiteral(((ExpressionContext)_localctx).ic.getLine(),((ExpressionContext)_localctx).ic.getCharPositionInLine()+1,LexerHelper.lexemeToInt(((ExpressionContext)_localctx).ic.getText()));
				}
				break;
			case 8:
				{
				setState(165);
				((ExpressionContext)_localctx).ID = match(ID);
				((ExpressionContext)_localctx).ast =  new Variable(((ExpressionContext)_localctx).ID.getLine(),((ExpressionContext)_localctx).ID.getCharPositionInLine()+1,((ExpressionContext)_localctx).ID.getText());
				}
				break;
			case 9:
				{
				setState(167);
				((ExpressionContext)_localctx).cc = match(CHAR_CONSTANT);
				((ExpressionContext)_localctx).ast =  new CharLiteral(((ExpressionContext)_localctx).cc.getLine(),((ExpressionContext)_localctx).cc.getCharPositionInLine()+1,LexerHelper.lexemeToChar(((ExpressionContext)_localctx).cc.getText()));
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(203);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(201);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(171);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(172);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 917504L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(173);
						((ExpressionContext)_localctx).e2 = expression(9);
						((ExpressionContext)_localctx).ast =  ArithmeticExpression.create(((ExpressionContext)_localctx).e1.ast.getLine(),((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(176);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(177);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__14 || _la==T__19) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(178);
						((ExpressionContext)_localctx).e2 = expression(8);
						((ExpressionContext)_localctx).ast =  ArithmeticExpression.create(((ExpressionContext)_localctx).e1.ast.getLine(),((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(181);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(182);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 132120576L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(183);
						((ExpressionContext)_localctx).e2 = expression(7);
						((ExpressionContext)_localctx).ast =  new ArithmeticComparison(((ExpressionContext)_localctx).e1.ast.getLine(),((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(186);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(187);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__26 || _la==T__27) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(188);
						((ExpressionContext)_localctx).e2 = expression(6);
						((ExpressionContext)_localctx).ast =  new LogicalComparison(((ExpressionContext)_localctx).e1.ast.getLine(),((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(191);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(192);
						match(T__11);
						setState(193);
						((ExpressionContext)_localctx).e2 = expression(0);
						setState(194);
						match(T__12);
						((ExpressionContext)_localctx).ast =  new ArrayIndexer(((ExpressionContext)_localctx).e1.ast.getLine(),((ExpressionContext)_localctx).e1.ast.getColumn(),((ExpressionContext)_localctx).e1.ast,((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(197);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(198);
						match(T__13);
						setState(199);
						((ExpressionContext)_localctx).ID = match(ID);
						((ExpressionContext)_localctx).ast =  new FieldAccess(((ExpressionContext)_localctx).e1.ast.getLine(),((ExpressionContext)_localctx).e1.ast.getColumn(),((ExpressionContext)_localctx).e1.ast,(((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null));
						}
						break;
					}
					} 
				}
				setState(205);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public List<Statement> ast = new ArrayList<>();
		public FuncInvocationContext funcInvocation;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public Token txt;
		public ArgumentsContext a;
		public ExpressionContext e;
		public BlockContext b;
		public BlockContext b1;
		public BlockContext b2;
		public FuncInvocationContext funcInvocation() {
			return getRuleContext(FuncInvocationContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_statement);
		try {
			setState(254);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(206);
				((StatementContext)_localctx).funcInvocation = funcInvocation();
				setState(207);
				match(T__6);
				_localctx.ast.add(((StatementContext)_localctx).funcInvocation.ast);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(210);
				((StatementContext)_localctx).e1 = expression(0);
				setState(211);
				match(T__28);
				setState(212);
				((StatementContext)_localctx).e2 = expression(0);
				setState(213);
				match(T__6);
				_localctx.ast.add(new Assignement(((StatementContext)_localctx).e1.ast.getLine(),((StatementContext)_localctx).e1.ast.getColumn(),((StatementContext)_localctx).e1.ast,((StatementContext)_localctx).e2.ast));
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(216);
				((StatementContext)_localctx).txt = match(T__29);
				setState(217);
				((StatementContext)_localctx).a = arguments();
				setState(218);
				match(T__6);
				((StatementContext)_localctx).a.ast.stream().forEach(w->{_localctx.ast.add(new Write(((StatementContext)_localctx).txt.getLine(),((StatementContext)_localctx).txt.getCharPositionInLine()+1,w));});
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(221);
				((StatementContext)_localctx).txt = match(T__30);
				setState(222);
				((StatementContext)_localctx).a = arguments();
				setState(223);
				match(T__6);
				((StatementContext)_localctx).a.ast.stream().forEach(r->{_localctx.ast.add(new Read(((StatementContext)_localctx).txt.getLine(),((StatementContext)_localctx).txt.getCharPositionInLine()+1,r));});
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(226);
				((StatementContext)_localctx).txt = match(T__31);
				setState(227);
				((StatementContext)_localctx).e = expression(0);
				setState(228);
				match(T__6);
				_localctx.ast.add(new Return(((StatementContext)_localctx).txt.getLine(),((StatementContext)_localctx).txt.getCharPositionInLine()+1,((StatementContext)_localctx).e.ast));
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(231);
				((StatementContext)_localctx).txt = match(T__32);
				setState(232);
				match(T__0);
				setState(233);
				((StatementContext)_localctx).e = expression(0);
				setState(234);
				match(T__1);
				setState(235);
				((StatementContext)_localctx).b = block();
				_localctx.ast.add(new While(((StatementContext)_localctx).txt.getLine(),((StatementContext)_localctx).txt.getCharPositionInLine()+1,((StatementContext)_localctx).e.ast, ((StatementContext)_localctx).b.ast));
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(238);
				((StatementContext)_localctx).txt = match(T__33);
				setState(239);
				match(T__0);
				setState(240);
				((StatementContext)_localctx).e1 = expression(0);
				setState(241);
				match(T__1);
				setState(242);
				((StatementContext)_localctx).b1 = block();
				_localctx.ast.add(new IfElse(((StatementContext)_localctx).txt.getLine(),((StatementContext)_localctx).txt.getCharPositionInLine()+1,((StatementContext)_localctx).e1.ast, ((StatementContext)_localctx).b1.ast,new ArrayList<Statement>()));
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(245);
				((StatementContext)_localctx).txt = match(T__33);
				setState(246);
				match(T__0);
				setState(247);
				((StatementContext)_localctx).e1 = expression(0);
				setState(248);
				match(T__1);
				setState(249);
				((StatementContext)_localctx).b1 = block();
				setState(250);
				match(T__34);
				setState(251);
				((StatementContext)_localctx).b2 = block();
				_localctx.ast.add(new IfElse(((StatementContext)_localctx).txt.getLine(),((StatementContext)_localctx).txt.getCharPositionInLine()+1,((StatementContext)_localctx).e1.ast, ((StatementContext)_localctx).b1.ast,((StatementContext)_localctx).b2.ast));
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public List<Statement> ast = new ArrayList<>();
		public StatementContext s;
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_block);
		int _la;
		try {
			setState(269);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__0:
			case T__14:
			case T__15:
			case T__29:
			case T__30:
			case T__31:
			case T__32:
			case T__33:
			case REAL_CONSTANT:
			case INT_CONSTANT:
			case ID:
			case CHAR_CONSTANT:
				enterOuterAlt(_localctx, 1);
				{
				setState(256);
				((BlockContext)_localctx).s = statement();
				_localctx.ast.addAll(((BlockContext)_localctx).s.ast);
				}
				break;
			case T__2:
				enterOuterAlt(_localctx, 2);
				{
				setState(259);
				match(T__2);
				setState(265);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1064078245890L) != 0)) {
					{
					{
					setState(260);
					((BlockContext)_localctx).s = statement();
					_localctx.ast.addAll(((BlockContext)_localctx).s.ast);
					}
					}
					setState(267);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(268);
				match(T__3);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncInvocationContext extends ParserRuleContext {
		public FuncInvocation ast;
		public Token ID;
		public ArgumentsContext a;
		public TerminalNode ID() { return getToken(CmmParser.ID, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public FuncInvocationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcInvocation; }
	}

	public final FuncInvocationContext funcInvocation() throws RecognitionException {
		FuncInvocationContext _localctx = new FuncInvocationContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_funcInvocation);
		try {
			setState(281);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(271);
				((FuncInvocationContext)_localctx).ID = match(ID);
				setState(272);
				match(T__0);
				setState(273);
				match(T__1);
				((FuncInvocationContext)_localctx).ast =  new FuncInvocation(((FuncInvocationContext)_localctx).ID.getLine(),((FuncInvocationContext)_localctx).ID.getCharPositionInLine()+1,new Variable(((FuncInvocationContext)_localctx).ID.getLine(),((FuncInvocationContext)_localctx).ID.getCharPositionInLine()+1,(((FuncInvocationContext)_localctx).ID!=null?((FuncInvocationContext)_localctx).ID.getText():null)), new ArrayList<Expression>());
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(275);
				((FuncInvocationContext)_localctx).ID = match(ID);
				setState(276);
				match(T__0);
				setState(277);
				((FuncInvocationContext)_localctx).a = arguments();
				setState(278);
				match(T__1);
				((FuncInvocationContext)_localctx).ast =  new FuncInvocation(((FuncInvocationContext)_localctx).ID.getLine(),((FuncInvocationContext)_localctx).ID.getCharPositionInLine()+1,new Variable(((FuncInvocationContext)_localctx).ID.getLine(),((FuncInvocationContext)_localctx).ID.getCharPositionInLine()+1,(((FuncInvocationContext)_localctx).ID!=null?((FuncInvocationContext)_localctx).ID.getText():null)), ((FuncInvocationContext)_localctx).a.ast);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public List<Expression> ast = new ArrayList<>();
		public ExpressionContext e1;
		public ExpressionContext e2;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_arguments);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(283);
			((ArgumentsContext)_localctx).e1 = expression(0);
			_localctx.ast.add(((ArgumentsContext)_localctx).e1.ast);
			setState(291);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__5) {
				{
				{
				setState(285);
				match(T__5);
				setState(286);
				((ArgumentsContext)_localctx).e2 = expression(0);
				_localctx.ast.add(((ArgumentsContext)_localctx).e2.ast);
				}
				}
				setState(293);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 5:
			return type_sempred((TypeContext)_localctx, predIndex);
		case 6:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean type_sempred(TypeContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 8);
		case 2:
			return precpred(_ctx, 7);
		case 3:
			return precpred(_ctx, 6);
		case 4:
			return precpred(_ctx, 5);
		case 5:
			return precpred(_ctx, 13);
		case 6:
			return precpred(_ctx, 12);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001)\u0127\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0004\u0000\u001a\b\u0000\u000b\u0000\f\u0000\u001b\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0005\u0001,\b\u0001\n\u0001\f\u0001/\t\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0005\u00014\b\u0001\n\u0001\f\u00017\t\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001<\b\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002C\b\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003N\b\u0003\n\u0003\f\u0003"+
		"Q\t\u0003\u0003\u0003S\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0005\u0004[\b\u0004\n\u0004\f\u0004^\t"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005"+
		"\u0005q\b\u0005\n\u0005\f\u0005t\t\u0005\u0001\u0005\u0001\u0005\u0004"+
		"\u0005x\b\u0005\u000b\u0005\f\u0005y\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005\u007f\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0005\u0005\u0086\b\u0005\n\u0005\f\u0005\u0089\t\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u00aa\b\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u00ca\b\u0006\n\u0006\f\u0006"+
		"\u00cd\t\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u00ff\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0005\b\u0108\b\b\n\b\f\b\u010b\t\b\u0001\b\u0003"+
		"\b\u010e\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0003\t\u011a\b\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0005\n\u0122\b\n\n\n\f\n\u0125\t\n\u0001\n\u0000\u0002\n\f"+
		"\u000b\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0000\u0004"+
		"\u0001\u0000\u0011\u0013\u0002\u0000\u000f\u000f\u0014\u0014\u0001\u0000"+
		"\u0015\u001a\u0001\u0000\u001b\u001c\u0142\u0000\u0019\u0001\u0000\u0000"+
		"\u0000\u0002;\u0001\u0000\u0000\u0000\u0004B\u0001\u0000\u0000\u0000\u0006"+
		"R\u0001\u0000\u0000\u0000\bT\u0001\u0000\u0000\u0000\n~\u0001\u0000\u0000"+
		"\u0000\f\u00a9\u0001\u0000\u0000\u0000\u000e\u00fe\u0001\u0000\u0000\u0000"+
		"\u0010\u010d\u0001\u0000\u0000\u0000\u0012\u0119\u0001\u0000\u0000\u0000"+
		"\u0014\u011b\u0001\u0000\u0000\u0000\u0016\u0017\u0003\u0002\u0001\u0000"+
		"\u0017\u0018\u0006\u0000\uffff\uffff\u0000\u0018\u001a\u0001\u0000\u0000"+
		"\u0000\u0019\u0016\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000"+
		"\u0000\u001b\u0019\u0001\u0000\u0000\u0000\u001b\u001c\u0001\u0000\u0000"+
		"\u0000\u001c\u001d\u0001\u0000\u0000\u0000\u001d\u001e\u0006\u0000\uffff"+
		"\uffff\u0000\u001e\u0001\u0001\u0000\u0000\u0000\u001f \u0003\b\u0004"+
		"\u0000 !\u0006\u0001\uffff\uffff\u0000!<\u0001\u0000\u0000\u0000\"#\u0003"+
		"\u0004\u0002\u0000#$\u0005&\u0000\u0000$%\u0005\u0001\u0000\u0000%&\u0003"+
		"\u0006\u0003\u0000&\'\u0005\u0002\u0000\u0000\'-\u0005\u0003\u0000\u0000"+
		"()\u0003\b\u0004\u0000)*\u0006\u0001\uffff\uffff\u0000*,\u0001\u0000\u0000"+
		"\u0000+(\u0001\u0000\u0000\u0000,/\u0001\u0000\u0000\u0000-+\u0001\u0000"+
		"\u0000\u0000-.\u0001\u0000\u0000\u0000.5\u0001\u0000\u0000\u0000/-\u0001"+
		"\u0000\u0000\u000001\u0003\u000e\u0007\u000012\u0006\u0001\uffff\uffff"+
		"\u000024\u0001\u0000\u0000\u000030\u0001\u0000\u0000\u000047\u0001\u0000"+
		"\u0000\u000053\u0001\u0000\u0000\u000056\u0001\u0000\u0000\u000068\u0001"+
		"\u0000\u0000\u000075\u0001\u0000\u0000\u000089\u0005\u0004\u0000\u0000"+
		"9:\u0006\u0001\uffff\uffff\u0000:<\u0001\u0000\u0000\u0000;\u001f\u0001"+
		"\u0000\u0000\u0000;\"\u0001\u0000\u0000\u0000<\u0003\u0001\u0000\u0000"+
		"\u0000=>\u0005\u0005\u0000\u0000>C\u0006\u0002\uffff\uffff\u0000?@\u0003"+
		"\n\u0005\u0000@A\u0006\u0002\uffff\uffff\u0000AC\u0001\u0000\u0000\u0000"+
		"B=\u0001\u0000\u0000\u0000B?\u0001\u0000\u0000\u0000C\u0005\u0001\u0000"+
		"\u0000\u0000DS\u0001\u0000\u0000\u0000EF\u0003\n\u0005\u0000FG\u0005&"+
		"\u0000\u0000GO\u0006\u0003\uffff\uffff\u0000HI\u0005\u0006\u0000\u0000"+
		"IJ\u0003\n\u0005\u0000JK\u0005&\u0000\u0000KL\u0006\u0003\uffff\uffff"+
		"\u0000LN\u0001\u0000\u0000\u0000MH\u0001\u0000\u0000\u0000NQ\u0001\u0000"+
		"\u0000\u0000OM\u0001\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000PS\u0001"+
		"\u0000\u0000\u0000QO\u0001\u0000\u0000\u0000RD\u0001\u0000\u0000\u0000"+
		"RE\u0001\u0000\u0000\u0000S\u0007\u0001\u0000\u0000\u0000TU\u0003\n\u0005"+
		"\u0000UV\u0005&\u0000\u0000V\\\u0006\u0004\uffff\uffff\u0000WX\u0005\u0006"+
		"\u0000\u0000XY\u0005&\u0000\u0000Y[\u0006\u0004\uffff\uffff\u0000ZW\u0001"+
		"\u0000\u0000\u0000[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000"+
		"\\]\u0001\u0000\u0000\u0000]_\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000"+
		"\u0000_`\u0005\u0007\u0000\u0000`\t\u0001\u0000\u0000\u0000ab\u0006\u0005"+
		"\uffff\uffff\u0000bc\u0005\b\u0000\u0000c\u007f\u0006\u0005\uffff\uffff"+
		"\u0000de\u0005\t\u0000\u0000e\u007f\u0006\u0005\uffff\uffff\u0000fg\u0005"+
		"\n\u0000\u0000g\u007f\u0006\u0005\uffff\uffff\u0000hi\u0005\u000b\u0000"+
		"\u0000iw\u0005\u0003\u0000\u0000jk\u0003\n\u0005\u0000kl\u0005&\u0000"+
		"\u0000lr\u0006\u0005\uffff\uffff\u0000mn\u0005\u0006\u0000\u0000no\u0005"+
		"&\u0000\u0000oq\u0006\u0005\uffff\uffff\u0000pm\u0001\u0000\u0000\u0000"+
		"qt\u0001\u0000\u0000\u0000rp\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000"+
		"\u0000su\u0001\u0000\u0000\u0000tr\u0001\u0000\u0000\u0000uv\u0005\u0007"+
		"\u0000\u0000vx\u0001\u0000\u0000\u0000wj\u0001\u0000\u0000\u0000xy\u0001"+
		"\u0000\u0000\u0000yw\u0001\u0000\u0000\u0000yz\u0001\u0000\u0000\u0000"+
		"z{\u0001\u0000\u0000\u0000{|\u0005\u0004\u0000\u0000|}\u0006\u0005\uffff"+
		"\uffff\u0000}\u007f\u0001\u0000\u0000\u0000~a\u0001\u0000\u0000\u0000"+
		"~d\u0001\u0000\u0000\u0000~f\u0001\u0000\u0000\u0000~h\u0001\u0000\u0000"+
		"\u0000\u007f\u0087\u0001\u0000\u0000\u0000\u0080\u0081\n\u0001\u0000\u0000"+
		"\u0081\u0082\u0005\f\u0000\u0000\u0082\u0083\u0005%\u0000\u0000\u0083"+
		"\u0084\u0005\r\u0000\u0000\u0084\u0086\u0006\u0005\uffff\uffff\u0000\u0085"+
		"\u0080\u0001\u0000\u0000\u0000\u0086\u0089\u0001\u0000\u0000\u0000\u0087"+
		"\u0085\u0001\u0000\u0000\u0000\u0087\u0088\u0001\u0000\u0000\u0000\u0088"+
		"\u000b\u0001\u0000\u0000\u0000\u0089\u0087\u0001\u0000\u0000\u0000\u008a"+
		"\u008b\u0006\u0006\uffff\uffff\u0000\u008b\u008c\u0005\u0001\u0000\u0000"+
		"\u008c\u008d\u0003\f\u0006\u0000\u008d\u008e\u0005\u0002\u0000\u0000\u008e"+
		"\u008f\u0006\u0006\uffff\uffff\u0000\u008f\u00aa\u0001\u0000\u0000\u0000"+
		"\u0090\u0091\u0003\u0012\t\u0000\u0091\u0092\u0006\u0006\uffff\uffff\u0000"+
		"\u0092\u00aa\u0001\u0000\u0000\u0000\u0093\u0094\u0005\u0001\u0000\u0000"+
		"\u0094\u0095\u0003\n\u0005\u0000\u0095\u0096\u0005\u0002\u0000\u0000\u0096"+
		"\u0097\u0003\f\u0006\u000b\u0097\u0098\u0006\u0006\uffff\uffff\u0000\u0098"+
		"\u00aa\u0001\u0000\u0000\u0000\u0099\u009a\u0005\u000f\u0000\u0000\u009a"+
		"\u009b\u0003\f\u0006\n\u009b\u009c\u0006\u0006\uffff\uffff\u0000\u009c"+
		"\u00aa\u0001\u0000\u0000\u0000\u009d\u009e\u0005\u0010\u0000\u0000\u009e"+
		"\u009f\u0003\f\u0006\t\u009f\u00a0\u0006\u0006\uffff\uffff\u0000\u00a0"+
		"\u00aa\u0001\u0000\u0000\u0000\u00a1\u00a2\u0005$\u0000\u0000\u00a2\u00aa"+
		"\u0006\u0006\uffff\uffff\u0000\u00a3\u00a4\u0005%\u0000\u0000\u00a4\u00aa"+
		"\u0006\u0006\uffff\uffff\u0000\u00a5\u00a6\u0005&\u0000\u0000\u00a6\u00aa"+
		"\u0006\u0006\uffff\uffff\u0000\u00a7\u00a8\u0005\'\u0000\u0000\u00a8\u00aa"+
		"\u0006\u0006\uffff\uffff\u0000\u00a9\u008a\u0001\u0000\u0000\u0000\u00a9"+
		"\u0090\u0001\u0000\u0000\u0000\u00a9\u0093\u0001\u0000\u0000\u0000\u00a9"+
		"\u0099\u0001\u0000\u0000\u0000\u00a9\u009d\u0001\u0000\u0000\u0000\u00a9"+
		"\u00a1\u0001\u0000\u0000\u0000\u00a9\u00a3\u0001\u0000\u0000\u0000\u00a9"+
		"\u00a5\u0001\u0000\u0000\u0000\u00a9\u00a7\u0001\u0000\u0000\u0000\u00aa"+
		"\u00cb\u0001\u0000\u0000\u0000\u00ab\u00ac\n\b\u0000\u0000\u00ac\u00ad"+
		"\u0007\u0000\u0000\u0000\u00ad\u00ae\u0003\f\u0006\t\u00ae\u00af\u0006"+
		"\u0006\uffff\uffff\u0000\u00af\u00ca\u0001\u0000\u0000\u0000\u00b0\u00b1"+
		"\n\u0007\u0000\u0000\u00b1\u00b2\u0007\u0001\u0000\u0000\u00b2\u00b3\u0003"+
		"\f\u0006\b\u00b3\u00b4\u0006\u0006\uffff\uffff\u0000\u00b4\u00ca\u0001"+
		"\u0000\u0000\u0000\u00b5\u00b6\n\u0006\u0000\u0000\u00b6\u00b7\u0007\u0002"+
		"\u0000\u0000\u00b7\u00b8\u0003\f\u0006\u0007\u00b8\u00b9\u0006\u0006\uffff"+
		"\uffff\u0000\u00b9\u00ca\u0001\u0000\u0000\u0000\u00ba\u00bb\n\u0005\u0000"+
		"\u0000\u00bb\u00bc\u0007\u0003\u0000\u0000\u00bc\u00bd\u0003\f\u0006\u0006"+
		"\u00bd\u00be\u0006\u0006\uffff\uffff\u0000\u00be\u00ca\u0001\u0000\u0000"+
		"\u0000\u00bf\u00c0\n\r\u0000\u0000\u00c0\u00c1\u0005\f\u0000\u0000\u00c1"+
		"\u00c2\u0003\f\u0006\u0000\u00c2\u00c3\u0005\r\u0000\u0000\u00c3\u00c4"+
		"\u0006\u0006\uffff\uffff\u0000\u00c4\u00ca\u0001\u0000\u0000\u0000\u00c5"+
		"\u00c6\n\f\u0000\u0000\u00c6\u00c7\u0005\u000e\u0000\u0000\u00c7\u00c8"+
		"\u0005&\u0000\u0000\u00c8\u00ca\u0006\u0006\uffff\uffff\u0000\u00c9\u00ab"+
		"\u0001\u0000\u0000\u0000\u00c9\u00b0\u0001\u0000\u0000\u0000\u00c9\u00b5"+
		"\u0001\u0000\u0000\u0000\u00c9\u00ba\u0001\u0000\u0000\u0000\u00c9\u00bf"+
		"\u0001\u0000\u0000\u0000\u00c9\u00c5\u0001\u0000\u0000\u0000\u00ca\u00cd"+
		"\u0001\u0000\u0000\u0000\u00cb\u00c9\u0001\u0000\u0000\u0000\u00cb\u00cc"+
		"\u0001\u0000\u0000\u0000\u00cc\r\u0001\u0000\u0000\u0000\u00cd\u00cb\u0001"+
		"\u0000\u0000\u0000\u00ce\u00cf\u0003\u0012\t\u0000\u00cf\u00d0\u0005\u0007"+
		"\u0000\u0000\u00d0\u00d1\u0006\u0007\uffff\uffff\u0000\u00d1\u00ff\u0001"+
		"\u0000\u0000\u0000\u00d2\u00d3\u0003\f\u0006\u0000\u00d3\u00d4\u0005\u001d"+
		"\u0000\u0000\u00d4\u00d5\u0003\f\u0006\u0000\u00d5\u00d6\u0005\u0007\u0000"+
		"\u0000\u00d6\u00d7\u0006\u0007\uffff\uffff\u0000\u00d7\u00ff\u0001\u0000"+
		"\u0000\u0000\u00d8\u00d9\u0005\u001e\u0000\u0000\u00d9\u00da\u0003\u0014"+
		"\n\u0000\u00da\u00db\u0005\u0007\u0000\u0000\u00db\u00dc\u0006\u0007\uffff"+
		"\uffff\u0000\u00dc\u00ff\u0001\u0000\u0000\u0000\u00dd\u00de\u0005\u001f"+
		"\u0000\u0000\u00de\u00df\u0003\u0014\n\u0000\u00df\u00e0\u0005\u0007\u0000"+
		"\u0000\u00e0\u00e1\u0006\u0007\uffff\uffff\u0000\u00e1\u00ff\u0001\u0000"+
		"\u0000\u0000\u00e2\u00e3\u0005 \u0000\u0000\u00e3\u00e4\u0003\f\u0006"+
		"\u0000\u00e4\u00e5\u0005\u0007\u0000\u0000\u00e5\u00e6\u0006\u0007\uffff"+
		"\uffff\u0000\u00e6\u00ff\u0001\u0000\u0000\u0000\u00e7\u00e8\u0005!\u0000"+
		"\u0000\u00e8\u00e9\u0005\u0001\u0000\u0000\u00e9\u00ea\u0003\f\u0006\u0000"+
		"\u00ea\u00eb\u0005\u0002\u0000\u0000\u00eb\u00ec\u0003\u0010\b\u0000\u00ec"+
		"\u00ed\u0006\u0007\uffff\uffff\u0000\u00ed\u00ff\u0001\u0000\u0000\u0000"+
		"\u00ee\u00ef\u0005\"\u0000\u0000\u00ef\u00f0\u0005\u0001\u0000\u0000\u00f0"+
		"\u00f1\u0003\f\u0006\u0000\u00f1\u00f2\u0005\u0002\u0000\u0000\u00f2\u00f3"+
		"\u0003\u0010\b\u0000\u00f3\u00f4\u0006\u0007\uffff\uffff\u0000\u00f4\u00ff"+
		"\u0001\u0000\u0000\u0000\u00f5\u00f6\u0005\"\u0000\u0000\u00f6\u00f7\u0005"+
		"\u0001\u0000\u0000\u00f7\u00f8\u0003\f\u0006\u0000\u00f8\u00f9\u0005\u0002"+
		"\u0000\u0000\u00f9\u00fa\u0003\u0010\b\u0000\u00fa\u00fb\u0005#\u0000"+
		"\u0000\u00fb\u00fc\u0003\u0010\b\u0000\u00fc\u00fd\u0006\u0007\uffff\uffff"+
		"\u0000\u00fd\u00ff\u0001\u0000\u0000\u0000\u00fe\u00ce\u0001\u0000\u0000"+
		"\u0000\u00fe\u00d2\u0001\u0000\u0000\u0000\u00fe\u00d8\u0001\u0000\u0000"+
		"\u0000\u00fe\u00dd\u0001\u0000\u0000\u0000\u00fe\u00e2\u0001\u0000\u0000"+
		"\u0000\u00fe\u00e7\u0001\u0000\u0000\u0000\u00fe\u00ee\u0001\u0000\u0000"+
		"\u0000\u00fe\u00f5\u0001\u0000\u0000\u0000\u00ff\u000f\u0001\u0000\u0000"+
		"\u0000\u0100\u0101\u0003\u000e\u0007\u0000\u0101\u0102\u0006\b\uffff\uffff"+
		"\u0000\u0102\u010e\u0001\u0000\u0000\u0000\u0103\u0109\u0005\u0003\u0000"+
		"\u0000\u0104\u0105\u0003\u000e\u0007\u0000\u0105\u0106\u0006\b\uffff\uffff"+
		"\u0000\u0106\u0108\u0001\u0000\u0000\u0000\u0107\u0104\u0001\u0000\u0000"+
		"\u0000\u0108\u010b\u0001\u0000\u0000\u0000\u0109\u0107\u0001\u0000\u0000"+
		"\u0000\u0109\u010a\u0001\u0000\u0000\u0000\u010a\u010c\u0001\u0000\u0000"+
		"\u0000\u010b\u0109\u0001\u0000\u0000\u0000\u010c\u010e\u0005\u0004\u0000"+
		"\u0000\u010d\u0100\u0001\u0000\u0000\u0000\u010d\u0103\u0001\u0000\u0000"+
		"\u0000\u010e\u0011\u0001\u0000\u0000\u0000\u010f\u0110\u0005&\u0000\u0000"+
		"\u0110\u0111\u0005\u0001\u0000\u0000\u0111\u0112\u0005\u0002\u0000\u0000"+
		"\u0112\u011a\u0006\t\uffff\uffff\u0000\u0113\u0114\u0005&\u0000\u0000"+
		"\u0114\u0115\u0005\u0001\u0000\u0000\u0115\u0116\u0003\u0014\n\u0000\u0116"+
		"\u0117\u0005\u0002\u0000\u0000\u0117\u0118\u0006\t\uffff\uffff\u0000\u0118"+
		"\u011a\u0001\u0000\u0000\u0000\u0119\u010f\u0001\u0000\u0000\u0000\u0119"+
		"\u0113\u0001\u0000\u0000\u0000\u011a\u0013\u0001\u0000\u0000\u0000\u011b"+
		"\u011c\u0003\f\u0006\u0000\u011c\u0123\u0006\n\uffff\uffff\u0000\u011d"+
		"\u011e\u0005\u0006\u0000\u0000\u011e\u011f\u0003\f\u0006\u0000\u011f\u0120"+
		"\u0006\n\uffff\uffff\u0000\u0120\u0122\u0001\u0000\u0000\u0000\u0121\u011d"+
		"\u0001\u0000\u0000\u0000\u0122\u0125\u0001\u0000\u0000\u0000\u0123\u0121"+
		"\u0001\u0000\u0000\u0000\u0123\u0124\u0001\u0000\u0000\u0000\u0124\u0015"+
		"\u0001\u0000\u0000\u0000\u0125\u0123\u0001\u0000\u0000\u0000\u0014\u001b"+
		"-5;BOR\\ry~\u0087\u00a9\u00c9\u00cb\u00fe\u0109\u010d\u0119\u0123";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}