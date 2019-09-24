/**
 * 
 */
google.charts.load('current', {'packages' : [ 'gauge']});
google.charts.setOnLoadCallback(drawGauges);
var ammeter, ammeterData, ammeterOptions
var flowmeter, flowmeterData, flowmeterOptions

function refreshHomePage(){
	refreshTaskTable()
	var myVar = setInterval(function(){
				refreshGauges()
				refreshTaskTable()
	}, 1000)
}

function drawGauges() {
	//Initialize the chart with static options
	ammeterOptions = {
		width : 100,
		height : 100,
		minorTicks : 5
	};

	flowmeterOptions = {
		width : 100,
		height : 100,
		minorTicks : 5
	};

	//Retrieve the dynamic options and update the chart options
	$.ajax({
		url : controllerURL + "action=getControllerConfig",
		dataType : 'json',
		async : true,
		success : function(optionData) {
			// alert(data.flowLimit)
			ammeterOptions.redFrom = Math.round(optionData.currentLimit)
			ammeterOptions.redTo = Math.round(optionData.currentLimit * 1.2)
			ammeterOptions.max = Math.round(optionData.currentLimit * 1.2)

			flowmeterOptions.redFrom = Math.round(optionData.flowLimit)
			flowmeterOptions.redTo = Math.round(optionData.flowLimit * 1.2)
			flowmeterOptions.max = Math.round(optionData.flowLimit * 1.2)
		}
	});

	//Initialize the gauges
	ammeterData = google.visualization.arrayToDataTable([[ 'Label', 'Value' ], [ 'MA', 0 ] ]);
	ammeter = new google.visualization.Gauge(document.getElementById('ammeter_div'));
	ammeter.draw(ammeterData, ammeterOptions);

	flowmeterData = google.visualization.arrayToDataTable([[ 'Label', 'Value' ], [ 'GPM', 0 ] ]);
	flowmeter = new google.visualization.Gauge(document.getElementById('flowmeter_div'));
	flowmeter.draw(flowmeterData, flowmeterOptions);
	
	//Load Data
	refreshGauges()
}

function refreshTaskTable(){	
	$.getJSON(controllerURL + "action=getTaskList", function(taskList) {
		$("#taskTable tbody tr").remove()
		theList = sortByKey(taskList.list, 'id')
		$.each(theList, function(key, val){
			
			// Grey out the text, and disable the button if the task has already completed
			var pClass = ""
			var btnClass = "btn btn-danger-outline"
			if (val.status < 220){
				pClass = " text-muted"
				btnClass = btnClass + " disabled"
			}
			pClass = "<P class='" + pClass + "'>"
			
			var rowClass = "active"
			if (val.status == 250){
				rowClass = rowClass + " iiHighlight"
			}
			rowClass = "class='" + rowClass + "'"
			
			var btnAction = "cancelTask(" + val.id + ")"
			var btnTaskEnd = "<td><button type='button' class='" + btnClass + "' onclick=" + btnAction + "><i class='fa fa-close' aria-hidden='true'></i></button></td>"
			
			var dateStarted = "-"
			if (val.dateStarted > 0 ){
				dateStarted = new Date(val.dateStarted).toLocaleString() 
			}

			var dateToEnd = "-"
			if (val.dateToEnd > 0 ){
				dateToEnd = new Date(val.dateToEnd).toLocaleString() 
			}

			var eStatus = "<td>" + pClass + val.statusText + "</p></td>"
			var eZone = "<td>" + pClass + val.zoneDescription + "</p></td>"
			var eStartTime = "<td>" + pClass + dateStarted + "</p></td>"
			var eRunTime = "<td>" + pClass + val.runTime + "</p></td>"
			var eEndTime = "<td>" + pClass + dateToEnd + "</p></td>"
			var eForcedEnd = "<td>" + pClass + new Date(val.forcedEndDate).toLocaleString() + "</p></td>"
			$("#taskTable > tbody:last-child").append("<tr " + rowClass + ">" + btnTaskEnd + eStatus + eZone + eStartTime + eEndTime + "</tr>")
		})
	})
}

function refreshGauges(){
	$.ajax({
		url : controllerURL + "action=getMetrics",
		dataType : 'json',
		async : true,
		success : function(metricsData) {
			// alert(data1.flow)
			ammeterData.setValue(0, 1, metricsData.current)
			flowmeterData.setValue(0, 1, metricsData.flow)
		}
	});
	ammeter.draw(ammeterData, ammeterOptions);
	flowmeter.draw(flowmeterData, flowmeterOptions);
}

function cancelTask(_taskID){
	$.ajax({
		crossDomain: true,
	    dataType: "json",
	    type:"get",
	    url: controllerURL + "action=cancelTask&taskID=" + _taskID,
	    success: function(data) {
	    	refreshTaskTable()
	    }
	})
}

function runCalibration(){
	alert("You are about to run system calibration")
	$.ajax({
		crossDomain: true,
	    dataType: "json",
	    type:"get",
	    url: controllerURL + "action=calibrate"
	})
}