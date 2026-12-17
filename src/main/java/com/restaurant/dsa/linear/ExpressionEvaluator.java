package com.restaurant.dsa.linear;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Phase 1: Linear Data Structures Implementation (CLO1)
 * Applying Stack for Simple Expression Handling.
 * 
 * Used for dynamic restaurant bill calculations, promotional discount evaluation,
 * and tax formula processing (e.g. "(subtotal * 0.90) + (service_charge * 1.05)").
 */
public class ExpressionEvaluator {

    public static class StepRecord {
        public String stepDescription;
        public String currentToken;
        public String stackState;
        public String outputState;

        public StepRecord(String stepDescription, String currentToken, String stackState, String outputState) {
            this.stepDescription = stepDescription;
            this.currentToken = currentToken;
            this.stackState = stackState;
            this.outputState = outputState;
        }
    }

    public static class EvaluationResult {
        public String infixExpression;
        public String postfixExpression;
        public double evaluatedValue;
        public List<StepRecord> conversionSteps;
        public List<StepRecord> evaluationSteps;

        public EvaluationResult(String infix, String postfix, double val) {
            this.infixExpression = infix;
            this.postfixExpression = postfix;
            this.evaluatedValue = val;
            this.conversionSteps = new ArrayList<>();
            this.evaluationSteps = new ArrayList<>();
        }
    }

    /**
     * Operator precedence mapping.
     */
    private static int getPrecedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
            case '%':
                return 2;
            case '^':
                return 3;
            default:
                return -1;
        }
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%' || c == '^';
    }

    /**
     * Converts Infix expression to Postfix (Reverse Polish Notation) using CustomStack.
     */
    public static String infixToPostfix(String infix, List<StepRecord> traceSteps) {
        StringBuilder postfix = new StringBuilder();
        CustomStack<Character> operatorStack = new CustomStack<>();

        // Replace spaces and tokenize
        String cleaned = infix.replaceAll("\\s+", "");
        int n = cleaned.length();

        for (int i = 0; i < n; i++) {
            char c = cleaned.charAt(i);

            // Handle multi-digit numbers and decimals
            if (Character.isDigit(c) || c == '.') {
                StringBuilder num = new StringBuilder();
                while (i < n && (Character.isDigit(cleaned.charAt(i)) || cleaned.charAt(i) == '.')) {
                    num.append(cleaned.charAt(i));
                    i++;
                }
                i--; // backtrack by 1
                postfix.append(num).append(" ");
                if (traceSteps != null) {
                    traceSteps.add(new StepRecord("Appended operand to output", num.toString(), 
                            stackToString(operatorStack), postfix.toString().trim()));
                }
            }
            // Handle opening parenthesis
            else if (c == '(') {
                operatorStack.push(c);
                if (traceSteps != null) {
                    traceSteps.add(new StepRecord("Pushed '(' to operator stack", "(", 
                            stackToString(operatorStack), postfix.toString().trim()));
                }
            }
            // Handle closing parenthesis
            else if (c == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    char popped = operatorStack.pop();
                    postfix.append(popped).append(" ");
                }
                if (!operatorStack.isEmpty() && operatorStack.peek() == '(') {
                    operatorStack.pop(); // discard '('
                }
                if (traceSteps != null) {
                    traceSteps.add(new StepRecord("Popped operators until matching '('", ")", 
                            stackToString(operatorStack), postfix.toString().trim()));
                }
            }
            // Handle operator
            else if (isOperator(c)) {
                while (!operatorStack.isEmpty() && getPrecedence(c) <= getPrecedence(operatorStack.peek())) {
                    char popped = operatorStack.pop();
                    postfix.append(popped).append(" ");
                }
                operatorStack.push(c);
                if (traceSteps != null) {
                    traceSteps.add(new StepRecord("Pushed operator '" + c + "' to stack", String.valueOf(c), 
                            stackToString(operatorStack), postfix.toString().trim()));
                }
            }
        }

        // Pop remaining operators
        while (!operatorStack.isEmpty()) {
            char popped = operatorStack.pop();
            if (popped != '(' && popped != ')') {
                postfix.append(popped).append(" ");
            }
        }

        if (traceSteps != null) {
            traceSteps.add(new StepRecord("Popped all remaining operators", "END", 
                    "[]", postfix.toString().trim()));
        }

        return postfix.toString().trim();
    }

    /**
     * Evaluates a Postfix expression using an Operand CustomStack.
     */
    public static double evaluatePostfix(String postfix, List<StepRecord> traceSteps) {
        CustomStack<Double> operandStack = new CustomStack<>();
        String[] tokens = postfix.split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            if (token.length() == 1 && isOperator(token.charAt(0))) {
                char op = token.charAt(0);
                if (operandStack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: insufficient operands");
                }
                double val2 = operandStack.pop();
                double val1 = operandStack.pop();
                double res = 0.0;

                switch (op) {
                    case '+': res = val1 + val2; break;
                    case '-': res = val1 - val2; break;
                    case '*': res = val1 * val2; break;
                    case '/': 
                        if (val2 == 0) throw new ArithmeticException("Division by zero");
                        res = val1 / val2; 
                        break;
                    case '%': res = val1 % val2; break;
                    case '^': res = Math.pow(val1, val2); break;
                }

                operandStack.push(res);
                if (traceSteps != null) {
                    traceSteps.add(new StepRecord(String.format("Evaluated: %.2f %c %.2f = %.2f", val1, op, val2, res), 
                            String.valueOf(op), operandStackToString(operandStack), String.format("%.2f", res)));
                }
            } else {
                try {
                    double val = Double.parseDouble(token);
                    operandStack.push(val);
                    if (traceSteps != null) {
                        traceSteps.add(new StepRecord("Pushed operand to stack", token, 
                                operandStackToString(operandStack), token));
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid token: " + token);
                }
            }
        }

        return operandStack.isEmpty() ? 0.0 : operandStack.pop();
    }

    /**
     * Evaluates a formula with variable replacements (e.g. subtotal, discount, tax).
     */
    public static EvaluationResult evaluateBillFormula(String infixFormula, Map<String, Double> variables) {
        String substituted = infixFormula;
        if (variables != null) {
            for (Map.Entry<String, Double> entry : variables.entrySet()) {
                substituted = substituted.replace(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }

        List<StepRecord> convSteps = new ArrayList<>();
        String postfix = infixToPostfix(substituted, convSteps);

        List<StepRecord> evalSteps = new ArrayList<>();
        double result = evaluatePostfix(postfix, evalSteps);

        EvaluationResult res = new EvaluationResult(infixFormula, postfix, result);
        res.conversionSteps = convSteps;
        res.evaluationSteps = evalSteps;
        return res;
    }

    private static String stackToString(CustomStack<Character> stack) {
        List<Character> list = stack.toList();
        return list.toString();
    }

    private static String operandStackToString(CustomStack<Double> stack) {
        List<Double> list = stack.toList();
        return list.toString();
    }
}
