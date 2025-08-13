const userObject={
	
	init: function(){
		const btnUpdate=document.getElementById('btn-update');
		const btnRemove=document.getElementById('btn-remove');
		
		if(btnUpdate){
			btnUpdate.addEventListener('click',(e)=>{
				e.preventDefault();
				
				this.updateUser();
			})	
		}
		
		if(btnRemove){
			btnRemove.addEventListener('click',(e)=>{
				e.preventDefault();
				
				this.deleteUser();
			})
		}
		
	},
	
	updateUser: function(){
		const user={
				id: document.querySelector('#id').value,
				username: document.querySelector('#username').value,
				password: document.querySelector('#password').value,
				email: document.querySelector('#email').value
		}
		fetch('/auth/info', {
			method:'POST',
			headers:{
				'Content-Type' : 'application/json; charset=utf-8'
			},
			body: JSON.stringify(user)
		})
		.then(response => response.json())
		.then(json=>{
			alert(json.data);
			if(json.status==200)
				window.location.href="/auth/info";
		}).catch(error=>{
			console.error("수정실패 "+error);
		})
	},
	
	deleteUser: function(){
			const id=document.querySelector('#id').value
			fetch(`/auth/user?id=${id}`, {
				method:'DELETE'
			})
			.then(response => response.json())
			.then(json=>{
				alert(json.data);
				if(json.status==200)
					window.location.href="/";
			}).catch(error=>{
				console.error("삭제실패 "+error);
			})
	}
}

userObject.init();