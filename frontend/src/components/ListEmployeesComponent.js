import React, { useEffect, useState } from 'react'
import EmployeeService from '../services/EmployeeService'
import { Link, useNavigate } from 'react-router-dom'


const ListEmployeesComponent = () => {
    const [employees,setEmployees] = useState([])
   

    const getAllEmployees = ()=>{
       EmployeeService.getAllEmployees().then((Response)=>{
        setEmployees(Response.data)
        console.log(Response.data)
       }).catch(error =>{
        console.log(error);
       });
    }

    useEffect(()=>{
       getAllEmployees();
    },[])

    const deleteEmployee = (empId)=>{
         EmployeeService.deleteEmployee(empId).then((response)=>{
            getAllEmployees();
         }).catch(error=>{
            console.log(error)
         })
    }

  return (
    <div className='container'>
        <h2 className='text-center'>List Employees</h2>
        <a href = "/add-employee" className='btn btn-primary mb-2'>Add Employee</a>
        <table className='table table-bordered table-striped'>
         <thead>
            <tr>
            <th>Employee Id</th>
            <th>Employee First Name</th>
            <th>Employee Last Name</th>
            <th>Employee Email Id</th>
            <th>Actions</th>
            </tr>
         </thead>
         <tbody>
            {
              employees.map(
                employee =>
                 <tr key={employee.id}>
                    <td>{employee.id}</td>
                    <td>{employee.firstName}</td>
                    <td>{employee.lastName}</td>
                    <td>{employee.email}</td>
                    <td>
                    <Link to={`/edit-employee/${employee.id}`} className='btn btn-info'>Update</Link>
                    <button className='btn btn-danger' onClick={()=>deleteEmployee(employee.id)}
                    style={{marginLeft:"10px"}}>Delete</button>
                    </td>
                 </tr>
              )
            }
         </tbody>
        </table>
      
    </div>
  )
}

export default ListEmployeesComponent
