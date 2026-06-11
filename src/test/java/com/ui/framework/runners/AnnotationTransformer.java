package com.ui.framework.runners;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class AnnotationTransformer implements IAnnotationTransformer {

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        // Automatically attach the RetryAnalyzer to all @Test methods executed by TestNG
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }
}