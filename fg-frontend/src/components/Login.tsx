import React, { useState } from 'react'
import { useDispatch, useSelector } from 'react-redux';
import { loginSuccess } from '../store/authSlice'

const Login = () => {

  const dispatch = useDispatch();
  const user=useSelector((state:any)=>state.auth.user)

  const[email,setEmail]=useState("");
  const[password,setPassword]=useState("");
  const[emailerror,setEmailerror]=useState("");
  const[passworderror,setPassworderror]=useState("");
  
  const handleForm= async(event:React.FormEvent<HTMLFormElement>)=>
  {
    event.preventDefault();
    console.log(email);
    console.log(password);
    setEmailerror("")
    setPassworderror("")
    if(email==="")
    {
      setEmailerror("Enter the email address")
    }

    if(password==="")
    {
      setPassworderror("Enter the password")
    }

    if(password==="" || email==="")
    {
      return;
    }

    const res= await fetch("http://localhost:8080/api/users/login",
      {
        method:"POST",
        headers:{
          "Content-Type":"application/json"
        },

      body:JSON.stringify(
        {
          email:email,
          password:password
        }
      )
    });

    const data=await res.json();
    dispatch(loginSuccess(data));

  }
  return (
    <div>
      <h1>Hello ! Welcome to Factory Guard</h1>
      <form onSubmit={handleForm}>
        <input value={email} placeholder='Enter the email address' onChange={(event)=> setEmail(event.target.value)}></input>
        <p>{emailerror}</p>
        <input value={password}placeholder='Enter the password' onChange={(event)=> setPassword(event.target.value)}></input>
        <p>{passworderror}</p>
        <button> Login </button>

        <p>Redux user:{user?user.name:"Not Logged in"}</p>

      </form>
    </div>
  )
}

export default Login
