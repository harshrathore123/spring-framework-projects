package com.springcore.spEL;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/spEL/spElconfig.xml");
		Demo dem = (Demo)context.getBean("demo");
		System.out.println(dem);
		
		SpelExpressionParser spelParser = new SpelExpressionParser();
		Expression expression = spelParser.parseExpression("2+3");
		System.out.println(expression.getValue());
	}

}
