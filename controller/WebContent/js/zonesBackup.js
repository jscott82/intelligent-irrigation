/**
 * 
 */
function autoRefreshZoneTable(){
	refreshZoneTable()
	var myVar = setInterval(refreshZoneTable, 3000)
}

function refreshZoneTable(){	
	$.getJSON(controllerURL + "action=getZoneList", function(zoneList) {
		$("#zoneTable tbody tr").remove()
		$.each(zoneList.zoneList, function(key, val){
			var lastActionDate = new Date(val.lastActionDate).toLocaleString()

			// Grey out the text, and disable the button if the zone is disabled
			var pClass = "text-primary"
			var btnClass = "btn btn-info-outline"
			if (!val.enabled){
				pClass = "text-muted"
				btnClass = btnClass + " disabled"
			}

			//Set the button state and action to align with current zone state (on/off)
			var btnState = "aria-pressed='false'"
			if (val.lastAction) {
				btnClass = btnClass + " active"
				btnState = "aria-pressed='true'"
					var btnAction = "stopZone(" + val.id + ")"
			} else {
				var btnAction = "startZone(" + val.id + "," + val.fillTime + ")"
			}

			//Build the column elements for the row
			var runButtonElement = "<td><button type='button' class='" + btnClass + "' " + btnState + " data-toggle='button' onclick=" + btnAction + "><i class='fa fa-tint fa-lg' aria-hidden='true'></i></button></td>"
			var descElement = "<td>" + val.description + "</td>"
			var lastActionElement = "<td class='hidden-xs-down'>" + lastActionDate + "</td>"
			var lastRunAmtElement = "<td class='hidden-sm-down'>" + val.lastRunAmount +"</td>"
			var editButtonElement = "<td><button type='button' class='btn btn-link hidden-xs-down' style='color: #428bca'><i class='fa fa-pencil' aria-hidden='true'></i></button></td>"
			$("#zoneTable > tbody:last-child").append("<tr class='active'>" + runButtonElement + descElement + lastActionElement + lastRunAmtElement + editButtonElement + "</tr>")
		})
	})
}

function startZone(_zoneID, _fillTime){
	$("#zoneFillModalHeader").text("Waiting " + _fillTime + " sec for Zone " + _zoneID + " to fill.")
	$("#zoneFillModal").modal("show")
	$.ajax({
		crossDomain: true,
	    dataType: "json",
	    type:"POST",
	    url: controllerURL + "action=startZone&zoneID=" + _zoneID,
	    success: function(data) {
	    	refreshZoneTable()
	    	$("#zoneFillModal").modal("hide")
	    	if (data.Code > 0){
	    		//alert("Failed to start zone:" + _zoneID + " " + data.Text)
	    		$("#zoneErrorModalHeader").text("Error Starting Zone : " + _zoneID)
	    		$("#zoneErrorModalBody").text(data.Text)
	    		$("#zoneErrorModal").modal("show")
	    	}
	    }
	})
}

function stopZone(_zoneID){
	$.ajax({
		crossDomain: true,
	    dataType: "json",
	    type:"POST",
	    url: controllerURL + "action=stopZone&zoneID=" + _zoneID,
	    success: function(data) {
	    	refreshZoneTable()
	    }
	})
}