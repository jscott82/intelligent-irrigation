package com.intelligentControlSystems.dataTypes;
public class ControllerConfig{
	Boolean fsEenabled = false; 
	int fsKFactor = 53;
	int  flowLimit = 0;
	int flowTolerance = 10;   
	
	Boolean csEnabled = false;
	int currentLimit = 0;
	int currentTolerance = 0;
	
	public void setFlowLimit(int _flowLimit){
		flowLimit = _flowLimit;
	}
	public int getFlowLimit(){
		return flowLimit;
	}

	public void setCurrentLimit(int _currentLimit){
		currentLimit = _currentLimit;
	}
	public int getCurrentLimit(){
		return currentLimit;
	}
}