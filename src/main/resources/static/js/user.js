const userObject={
	
	init: function(){
		const btnSave=document.getElementById('btn-save');
		
		if(btnSave){
			btnSave.addEventListener('click',(e)=>{
				e.preventDefault();
				
				this.insertUser();
			})	
		}
		
	},
	
	insertUser:function(){
		const user={
			username:document.getElementById('username').value,
			password:document.getElementById('password').value,
			email:document.getElementById('email').value
		}
		fetch("/auth/join", {
		  method: "POST",
		  headers: {
		    "Content-Type": "application/json; charset=UTF-8",
		  },
		  body: JSON.stringify(user),
		}).then(response => response.json())
		.then(json => {
			if(json.status == 400){
				alert(json.data);
				return;
			}
			window.location.href="/";
		});		
	},
}

userObject.init();