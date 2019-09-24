/**
 * 
 */
function refreshWeatherTable(){	
	$.getJSON(controllerURL + "action=getWeatherSummary", function(weatherList) {
		$.each(weatherList.list, function(key, val){
			var eDate = "<td>" + new Date(val.dateHour).toDateString() + "</td>"
			var eTemp = "<td>" + val.temperature + "</td>"
			var ePOP = "<td>" + val.pop + "</td>"
			var eQty = "<td>" + val.precipitationQTY.toPrecision(2) + "</td>"
			var eDew = "<td>" + val.dewPoint + "</td>"
			var eHum = "<td>" + val.relativeHumidity + "</td>"
			var ewind = "<td>" + val.windSpeed + "</td>"
			var eCloud = "<td>" + val.cloudCover + "</td>"
			$("#jobTable > tbody:last-child").append("<tr class='active'>" + eDate + eTemp + ePOP + eQty + eDew + eHum + ewind + eCloud + "</tr>")
		})
	})
}