package com.empresa.pedidos;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "com.empresa.pedidos", importOptions = ImportOption.DoNotIncludeTests.class)
public class ArquitecturaTest {

    @ArchTest
    public static final ArchRule fachada_debe_ser_punto_entrada = classes()
            .that().resideInAPackage("..adaptadores.facade..")
            .should().onlyBeAccessed().byAnyPackage(
                    "..adaptadores.rest..",
                    "..adaptadores.facade..");
}
