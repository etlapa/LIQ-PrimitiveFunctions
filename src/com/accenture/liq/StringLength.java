package com.accenture.liq;

import org.apache.log4j.Logger;

import com.misys.liq.bm.main.goodies.LiqMNEvaluator;
import com.misys.liq.bm.main.goodies.LiqMNPrimitiveScriptFunction;
import com.misys.liq.logging.LoggerUtils;

public class StringLength extends LiqMNPrimitiveScriptFunction {
	private static Logger LOGGER = LoggerUtils.getLogger(StringLength.class);

	public StringLength() {
		this.name = "MY.XQ.UTIL.STRINGSIZE";
		LOGGER.info("Loading function: " + this.name);
		addParameterNamed(":string");
	}

	@Override
	public void value(Object e) {
		String inputString = (String) ((LiqMNEvaluator) e).topFrame().reference(":string");
		((LiqMNEvaluator) e).returnValue(new Integer(inputString.length()));
	}
}
