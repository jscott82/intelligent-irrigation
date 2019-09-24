/**
 * 
 */
function refreshScheduleTable(){	
	$.getJSON(controllerURL + "action=getScheduleList", function(scheduleList) {
		$("#scheduleTable tbody tr").remove()
		$.each(scheduleList.list, function(key, val){
			// Grey out the text, and disable the button if the zone is disabled
			var pClass = "text-primary"
			var btnClass = "btn btn-info-outline"
			
			var enabledIcon = "fa fa-2x fa-toggle-off"
			if (val.enabled){
				var enabledIcon = "fa fa-2x fa-toggle-on"
			}
				
			var btnAction = "submitSchedule(" + val.id +")"
			var eRunButton = "<td><button type='button' class='" + btnClass + "' onclick=" + btnAction + "><i class='fa fa-bolt '></i></button></td>"
			var eEnabled = "<td><button type='button' class='btn btn-link hidden-xs-down' onclick='toggleEnableSchedule(" + val.id + ")'><i class='" + enabledIcon +"' aria-hidden='true'></i></button></td>"
			var eDescription = "<td>" + val.description + "</td>"
			var eAllowedDays = "<td>" + val.allowedDays + "</td>"
			var eStartTime = "<td>" + val.startTime + "</td>"
			var eJobList = "<td>" + val.jobList + "</td>"
			$("#scheduleTable > tbody:last-child").append("<tr class='active'>" + eRunButton + eEnabled + eDescription + eAllowedDays + eStartTime + eJobList + "</tr>")
		})
	})
}
function submitSchedule(_scheduleID){
	$.ajax({
		crossDomain: true,
	    dataType: "json",
	    type:"get",
	    url: controllerURL + "action=forceSchedule&scheduleID=" + _scheduleID,
	    success: function(data) {
	    	refreshScheduleTable()
	    }
	})
}

function toggleEnableSchedule(_scheduleID){
	$.ajax({
		crossDomain: true,
	    dataType: "json",
	    type:"get",
	    url: controllerURL + "action=toggleEnableSchedule&scheduleID=" + _scheduleID,
	    success: function(data) {
	    	refreshScheduleTable()
	    }
	})
}