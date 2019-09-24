package com.intelligentControlSystems.dataTypes;

import java.io.File;
import java.util.ArrayList;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

import javax.xml.bind.annotation.XmlElement;

@XmlRootElement
public class TaskList{
	private ArrayList<Task> taskArray;
	private String fileName = "";
	
	
	@XmlElement (name="Task")
	public synchronized void setList(ArrayList<Task> _taskArray){
		taskArray = _taskArray;
		writeToDisk();
	}
		
	public synchronized ArrayList<Task> getList(){
		return taskArray;
	}

	public synchronized void initialize(String _fileName){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "TaskList.Init", "Initializing Task List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				if (file.canRead()){
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.Init", _fileName + ": found, reading file");
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(TaskList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					TaskList tempList = (TaskList) unmarshaller.unmarshal(file);
					taskArray = tempList.getList();
				} else {
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.Init", _fileName + ": not found");
				}
				if (taskArray == null){
					taskArray = new ArrayList<Task>();
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
	}

	public synchronized Task getTaskByIndex (int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.GetTask", "Getting task, taskIndex:" + _index);
		return taskArray.get(_index);
	}
	
	public synchronized int getTaskIndexByID (int _ID){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.GetByID", "Getting task, taskID=" + _ID);
		Task task = new Task();
		for (int i=0; i < taskArray.size(); i++){
			task = taskArray.get(i);
			if (task.getID() == _ID){
				return i;
			}
		}
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "TaskList.GetindexByID", "ID not found. taskID=" + _ID);
		return 0;
	}
	
	public synchronized void addTask(Task _task){
		int maxID = 0;
		for (Task task : taskArray){
			if (task.ID > maxID){
				maxID = task.ID;
			}
		}
		_task.ID = maxID + 1;
		taskArray.add(_task);
		writeToDisk();
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.AddTask", "Task added. taskID=" + taskArray.size());
	}
	
	public synchronized void updateTask(int _index, Task _task){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.SetTask", "Updating Task. taskIndex:" + _index);
		taskArray.set(_index, _task);
		writeToDisk();
	}

	public synchronized void removeTask(int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.RemoveTask", "Remove Task. taskIndex:" + _index);
		taskArray.remove(_index);
		writeToDisk();
	}

	private void writeToDisk(){ 
		// If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			Logger.logEvent(Codes.LOGLEVEL_FINEST, "TaskList.Writing", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(TaskList.class);
				Marshaller marshaller = JaxbContext.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(this, file);
				//marshaller.marshal(this, System.out);
			} catch (JAXBException e) {
				e.printStackTrace();
			}
		}
	}
}
