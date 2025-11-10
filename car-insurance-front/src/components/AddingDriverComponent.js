import { useState, useEffect } from "react";
import { getDrivers, getSearchedDrivers } from "../services/DriverService";

export default function AddingDriverComponent(props) {

  const [drivers, setDrivers] = useState([]);
  const [currentPage, setCurrentPage] = useState(1);
  const [postsPerPage, setPostsPerPage] = useState(8);

  const lastPostIndex = currentPage * postsPerPage;
  const firstPostIndex = lastPostIndex - postsPerPage;
  const currentPosts = drivers.slice(firstPostIndex, lastPostIndex);

  const [searchText, setSearchText] = useState("");

  const [selectedDrivers, setSelectedDrivers] = useState([]);

  useEffect(() => {
    getDrivers().then((response) => {
      setDrivers(response.data);
    });
  }, []);

  const searchDrivers = (e) => {
    e.preventDefault();
    console.log(searchText);
    // poziva metod iz servisa da BE vrati odgovarajuce subscribere
    getSearchedDrivers(searchText).then((response) => {
      if (response.data.length === 0) {
        alert("There is no drivers for entered JMBG value.");
      } else {
        setDrivers(response.data);
      }
    });
  }

  const handleDriverSelection = (e, id) => {
    const isChecked = e.target.checked;

    if (isChecked && selectedDrivers.length < 4) {
      setSelectedDrivers([...selectedDrivers, id]);
    } else {
      setSelectedDrivers(selectedDrivers.filter((driverId) => driverId !== id));
    }
  };

  function DriverAccordion({driver,id}) {
    return (
      <div className="accordion-item">
        <h2 className="accordion-header" id={`heading-${id}`}>
        <button className="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target={`#collapse-${id}`} aria-expanded="false" aria-controls={`collapse-${id}`}>
            Driver {id+1}
          </button>
        </h2>
        <div id={`collapse-${id}`} className="accordion-collapse collapse" aria-labelledby={`heading-${id}`} data-bs-parent="#accordionFlushExample">
        <div className="accordion-body">
            <p>First name: {driver.firstName}</p>
            <p>Last name: {driver.lastName}</p>
            <p>Birth date: {driver.birth}</p>
            <p>JMBG: {driver.jmbg}</p>
          </div>
        </div>
      </div>
    );
  }

  const addDrivers = (e) => {
  //  e.preventDefault
    props.sendDriver(selectedDrivers).then(
      (response) => {
          alert("Successful adding");
      }, (error) => {
          alert("Operation failed");
      }
  );
  }  

  return (
    <div>
      <br />
      <form onSubmit={(e) => searchDrivers(e)}>
        <div className="input-group">
          <div className="form-outline">
            <input type="number" id="form1" className="form-control" placeholder="jmbg" onChange={(e) => { setSearchText(e.target.value) }}
            />
          </div>
          <button type="submit" className="btn btn-primary">
            <i className="fas fa-search">Search</i>
          </button>
        </div>
      </form>
      <br />
      <table className="table border shadow">
        <thead>
          <tr>
            <th scope="col">First name</th>
            <th scope="col">Last name</th>
            <th scope="col">Birth date</th>
            <th scope="col">JMBG</th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          {currentPosts.map((driver) => (
            <tr key={driver.id}>
              <td> {driver.firstName}</td>
              <td> {driver.lastName}</td>
              <td> {driver.birth}</td>
              <td> {driver.jmbg}</td>
              <td><input
                type="checkbox"
                checked={selectedDrivers.includes(driver.id)}
                onChange={(e) => handleDriverSelection(e, driver.id)}
                disabled={selectedDrivers.length === 4 && !selectedDrivers.includes(driver.id)}
              /></td>
            </tr>
          ))}
        </tbody>
      </table>
      <div className="accordion accordion-flush" id="accordionFlushExample">
        {selectedDrivers.map((driverId, index) => {
          const driver = drivers.find((driver) => driver.id === driverId);
          return <DriverAccordion key={index} driver={driver}  id={index}/>;
        })}
      </div>
      <button className="btn btn-outline-primary" type="button"  onClick={(e) => addDrivers(e)}>Add drivers</button>
    </div >
  );
}