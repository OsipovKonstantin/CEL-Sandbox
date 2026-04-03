package org.example.cel;

import dev.cel.common.CelAbstractSyntaxTree;
import dev.cel.common.CelFunctionDecl;
import dev.cel.common.CelOverloadDecl;
import dev.cel.common.CelValidationException;
import dev.cel.common.types.SimpleType;
import dev.cel.compiler.CelCompiler;
import dev.cel.compiler.CelCompilerFactory;
import dev.cel.runtime.CelEvaluationException;
import dev.cel.runtime.CelRuntime;
import dev.cel.runtime.CelRuntimeFactory;
import lombok.experimental.UtilityClass;

import java.util.List;

@UtilityClass
public class CelEngine {
    private static final CelRuntime CEL_RUNTIME = CelRuntimeFactory.standardCelRuntimeBuilder()
            .addFunctionBindings(
                    CelRuntime.CelFunctionBinding.from("get_bit_from_int", List.of(Object.class, Object.class),
                            CelFunctions::getBit)).build();
    private final CelCompiler CEL_COMPILER = CelCompilerFactory.standardCelCompilerBuilder()
            .addVar("_value", SimpleType.INT)
            .addFunctionDeclarations(CelFunctionDecl.newFunctionDeclaration("getBit",
                            CelOverloadDecl.newGlobalOverload("get_bit_from_int",
                                    SimpleType.BOOL,
                                    List.of(SimpleType.INT, SimpleType.INT))
                    )
            )
            .build();

    public static CelRuntime.Program prepareProgram(String expression) throws CelValidationException,
            CelEvaluationException {
        CelAbstractSyntaxTree ast = CEL_COMPILER.compile(expression).getAst();
        return CEL_RUNTIME.createProgram(ast);
    }
}
