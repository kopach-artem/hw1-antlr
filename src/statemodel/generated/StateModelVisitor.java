// Generated from C:/Users/kopac/OneDrive/Documents/hazi/StateModel/mdsd-2024-antlr-hw/src/statemodel/StateModel.g4 by ANTLR 4.13.2
package statemodel.generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link StateModelParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface StateModelVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModel(StateModelParser.ModelContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#statesBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatesBlock(StateModelParser.StatesBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#stateDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStateDecl(StateModelParser.StateDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#labelBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabelBlock(StateModelParser.LabelBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#idList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdList(StateModelParser.IdListContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#transitionsBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransitionsBlock(StateModelParser.TransitionsBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#transitionStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransitionStmt(StateModelParser.TransitionStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#transitionsSchemeDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransitionsSchemeDecl(StateModelParser.TransitionsSchemeDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#transitionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransitionDecl(StateModelParser.TransitionDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#transitionType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTransitionType(StateModelParser.TransitionTypeContext ctx);
}