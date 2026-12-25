
import { useSelector } from 'react-redux'
import './App.css'
import Login from './components/Login'
import ManagerDashboard from './components/ManagerDashboard';
import QADashboard from './components/QADashboard';

function App() {

  const user= useSelector((state:any)=>state.auth.user);
  if(!user)
  {
    <Login/>
  }
  if(user.role=="MANAGER")
  {
    return <ManagerDashboard/>
  }
  if(user.role=="QA")
  {
    return <QADashboard/>
  }

  return (
    <>
      <h1>Unauth User</h1>
      
    </>
  )
}

export default App
