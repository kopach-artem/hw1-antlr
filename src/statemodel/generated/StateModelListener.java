// Generated from C:/Users/kopac/OneDrive/Documents/hazi/StateModel/mdsd-2024-antlr-hw/src/statemodel/StateModel.g4 by ANTLR 4.13.2
package statemodel.generated;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link StateModelParser}.
 */
public interface StateModelListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 */
	void enterModel(StateModelParser.ModelContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 */
	void exitModel(StateModelParser.ModelContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#statesBlock}.
	 * @param ctx the parse tree
	 */
	void enterStatesBlock(StateModelParser.StatesBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#statesBlock}.
	 * @param ctx the parse tree
	 */
	void exitStatesBlock(StateModelParser.StatesBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#stateDecl}.
	 * @param ctx the parse tree
	 */
	void enterStateDecl(StateModelParser.StateDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#stateDecl}.
	 * @param ctx the parse tree
	 */
	void exitStateDecl(StateModelParser.StateDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#labelBlock}.
	 * @param ctx the parse tree
	 */
	void enterLabelBlock(StateModelParser.LabelBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#labelBlock}.
	 * @param ctx the parse tree
	 */
	void exitLabelBlock(StateModelParser.LabelBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#idList}.
	 * @param ctx the parse tree
	 */
	void enterIdList(StateModelParser.IdListContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#idList}.
	 * @param ctx the parse tree
	 */
	void exitIdList(StateModelParser.IdListContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#transitionsBlock}.
	 * @param ctx the parse tree
	 */
	void enterTransitionsBlock(StateModelParser.TransitionsBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#transitionsBlock}.
	 * @param ctx the parse tree
	 */
	void exitTransitionsBlock(StateModelParser.TransitionsBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#transitionStmt}.
	 * @param ctx the parse tree
	 */
	void enterTransitionStmt(StateModelParser.TransitionStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#transitionStmt}.
	 * @param ctx the parse tree
	 */
	void exitTransitionStmt(StateModelParser.TransitionStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#transitionsSchemeDecl}.
	 * @param ctx the parse tree
	 */
	void enterTransitionsSchemeDecl(StateModelParser.TransitionsSchemeDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#transitionsSchemeDecl}.
	 * @param ctx the parse tree
	 */
	void exitTransitionsSchemeDecl(StateModelParser.TransitionsSchemeDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#transitionDecl}.
	 * @param ctx the parse tree
	 */
	void enterTransitionDecl(StateModelParser.TransitionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#transitionDecl}.
	 * @param ctx the parse tree
	 */
	void exitTransitionDecl(StateModelParser.TransitionDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#transitionType}.
	 * @param ctx the parse tree
	 */
	void enterTransitionType(StateModelParser.TransitionTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#transitionType}.
	 * @param ctx the parse tree
	 */
	void exitTransitionType(StateModelParser.TransitionTypeContext ctx);
}