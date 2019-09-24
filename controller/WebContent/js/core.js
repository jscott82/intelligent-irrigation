/**
 * 
 */

var controllerURL = "/controller?"
//var controllerURL = "http://ii/controller?"
//var controllerURL = "http://192.168.0.24/iiController/controller?"
	
function sortByKey(array, key) {
	return array.sort(function(a, b) {
		var x = a[key]; var y = b[key];
        return ((x < y) ? 1 : ((x > y) ? -1 : 0));
	});
}