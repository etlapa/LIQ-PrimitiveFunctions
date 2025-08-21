package com.accenture.liq;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;

import com.misys.liq.bm.main.goodies.LiqMNEvaluator;
import com.misys.liq.bm.main.goodies.LiqMNPrimitiveScriptFunction;
import com.misys.liq.logging.LoggerUtils;

public class BranchValidation extends LiqMNPrimitiveScriptFunction {
	private static final int BRANCH_LENGTH = 8;
	private static Logger LOGGER = LoggerUtils.getLogger(BranchValidation.class);

	public BranchValidation() {
		this.name = "MY.XQ.UTIL.IS_BRANCH";
		LOGGER.info("Loading function: " + this.name);
		addParameterNamed(":string");
	}

	@Override
	public void value(Object e) {
		String inputString = (String) ((LiqMNEvaluator) e).topFrame().reference(":string");
		
		boolean isValid = isValidBranch(inputString);
		
		((LiqMNEvaluator) e).returnValue(new Boolean(isValid));
	}

	private boolean isValidBranch(String inputString) {
		boolean isValid = false;
		
		if(StringUtils.isNotBlank(inputString)&&inputString.length()==BRANCH_LENGTH) {
			isValid = true;
		}
		
		return isValid;
	}
}
