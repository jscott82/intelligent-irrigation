package com.intelligentControlSystems.dataTypes;

import java.io.File;
import java.util.ArrayList;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;

import com.intelligentControlSystems.helperFunctions.Logger;

import javax.xml.bind.annotation.XmlElement;

@XmlRootElement
public class JobList{
	private ArrayList<Job> jobArray;
	private String fileName = "";

	@XmlElementWrapper (name="Jobs")
	@XmlElement (name="Job")
	public synchronized void setList(ArrayList<Job> _jobArray){
		jobArray = _jobArray;
		writeToDisk();
	}
	
	public synchronized ArrayList<Job> getList(){
		return jobArray;
	}
	
	public synchronized void initialize(String _fileName){
		Logger.logEvent(Codes.LOGLEVEL_CONFIG, "JobList.Init", "Initializing Job List");
		// SafeGaurd to prevent initializing twice
		if (fileName.isEmpty()){
			try {
				File file = new File(_fileName);
				if (file.canRead()){
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Init", "JobList file found, reading file:" + _fileName);
					JAXBContext jaxbContext;
					jaxbContext = JAXBContext.newInstance(JobList.class);
					Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
					JobList tempList = (JobList) unmarshaller.unmarshal(file);
					jobArray = tempList.getList();
				} else {
					Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Init", _fileName + ": not found");
				}
				if (jobArray == null){
					jobArray = new ArrayList<Job>(); 
				}
			} catch (JAXBException e) {
				e.printStackTrace();
			}
			fileName = _fileName;
		}
	}
	
	public synchronized Job getJobByIndex(int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Get", "Getting job, Index=" + _index);
		return jobArray.get(_index);
	}
	
	public synchronized Job getJobByID(int _ID){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Get", "Getting job, ID=" + _ID);
		Job job = new Job();
		for (int i=0; i < jobArray.size(); i++){
			job = jobArray.get(i);
			if (job.getID() == _ID){
				return job;
			}
		}
		Logger.logEvent(Codes.LOGLEVEL_WARNING, "JobList.Get", "ID not found. jobID=" + _ID);
		return null;
	}

	public synchronized void addjob(Job _job){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Add", "Adding Job, ID=" + _job.getID());
		jobArray.add(_job);
		writeToDisk();
	}
	
	public synchronized void updateJob(int _index, Job _job){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Update", "Updating job. Index=" + _index);
		jobArray.set(_index, _job);
		writeToDisk();
	}

	public synchronized void removeJob(int _index){
		Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Remove", "Removeing job. Index=" + _index);
		jobArray.remove(_index);
		writeToDisk();
	}

	private void writeToDisk(){ 
		// If this is the result of the initialize, filename will not be set, so skip it....
		if (!fileName.isEmpty()){
			Logger.logEvent(Codes.LOGLEVEL_FINEST, "JobList.Writing", "Saving to file:" + fileName);
			try {
				File file = new File(fileName);
				JAXBContext JaxbContext;
				JaxbContext = JAXBContext.newInstance(JobList.class);
				Marshaller marshaller = JaxbContext.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(this, file);
				//	marshaller.marshal(this, System.out);
			} catch (JAXBException e) {
				e.printStackTrace();
			}
		}
	}
}
