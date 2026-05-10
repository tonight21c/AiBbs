<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
</head>
<body>
<!-- root -->
<div id="root"></div>


<script src="https://unpkg.com/react@16/umd/react.production.min.js" crossorigin></script>
<script src="https://unpkg.com/react-dom@16/umd/react-dom.production.min.js" crossorigin></script>


<script type="text/javascript">

	let element = React.createElement('h1', {}, 'Hello React!') 
    ReactDOM.render(element, document.getElementById('root')); 
</script>




</body>


</html>