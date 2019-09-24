/**
 * 
 */
function refreshJobTable(){	
	$.getJSON(controllerURL + "action=getJobList", function(jobList) {
		$.each(jobList.list, function(key, val){
			var id = "<td>" + val.id + "</td>"
			var description = "<td>" + val.description + "</td>"
			var type = "<td>" + val.jobType + "</td>"
			var runTime = "<td>" + val.runTime + "</td>"
			var zoneID = "<td>" + val.zoneID + "</td>"
			$("#jobTable > tbody:last-child").append("<tr class='active'>" + id + description + type + runTime + zoneID + "</tr>")
		})
	})
}