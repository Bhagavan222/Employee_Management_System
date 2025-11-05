import { BrowserRouter, Routes, Route } from 'react-router-dom';
import './App.css';
import ListEmployeesComponent from './components/ListEmployeesComponent';
import HeaderComponent from './components/HeaderComponent';
import FooterComponent from './components/FooterComponent';
import AddEmployeeComponent from './components/AddEmployeeComponent';


function App() {
  return (
    <div>
      <BrowserRouter>
        <HeaderComponent />
        <div className="container">
          <Routes>
            <Route path="/" element={<ListEmployeesComponent />} />
            <Route path="/employees" element={<ListEmployeesComponent />} />
            <Route path="/add-employee" element={<AddEmployeeComponent/>} />
            <Route path="/edit-employee/:id" element={<AddEmployeeComponent/>} />
          </Routes>
        </div>
        <FooterComponent />
      </BrowserRouter>
    </div>
  );
}

export default App;
