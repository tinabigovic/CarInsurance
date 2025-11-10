import { useState, useEffect } from "react";
import { getGenders } from "../services/SubscriberService";
import { getMaritalStatuses } from "../services/SubscriberService";
import { getSubscriberRoles } from "../services/SubscriberRoleService";
import AddressSettingSubs from "./AddressSettingSubs";
import "./styles.css";

function NewSubscriber(props) {

  const [subscriber, setSubscriber] = useState({
    firstName: "",
    lastName: "",
    jmbg: "",
    birth: "",
    gender: "",
    maritalStatus: "",
    subscriberRole: "",
    contact: "",
    address: ""
  });


  const handleChange = (e) => {
    const { name, value } = e.target;
    setSubscriber((prev) => {
      return { ...prev, [name]: value };
    })
  }

  const handleSubmit = (e) => {
    e.preventDefault();
    console.log(subscriber);
    props.sendSubscriberInfo(subscriber);
  }

  // objekat contact se kreira na formi, unutar subscribera
  const [contactObj, setContactObj] = useState({
    homePhone: "",
    mobilePhone: "",
    email: ""
  });

  const handleContactInfoChange = (e) => {
    console.log(e.target.name + " " + e.target.value);
    const { name, value } = e.target;
    // menjam objekat contact
    setContactObj((prev) => {
      return { ...prev, [name]: value };
    })
    // menjam objekat subscriber
    setSubscriber((prev) => {
      return { ...prev, contact: contactObj };
    })
  }

  const [genders, setGenders] = useState([]);

  useEffect(() => {
    getGenders().then((response) => {
      setGenders(response.data);
    });
  }, []);

  const [maritalStatuses, setMaritalStatuses] = useState([]);

  useEffect(() => {
    getMaritalStatuses().then((response) => {
      setMaritalStatuses(response.data);
    });
  }, []);

  const [subscriberRoles, setSubscriberRoles] = useState([]);

  useEffect(() => {
    getSubscriberRole();
  }, []);

  const getSubscriberRole = () => {
    getSubscriberRoles().then((response) => {
      setSubscriberRoles(response.data);
    });
  };

  // metod koji prima address iz Address komponente i cuva ga 

  const setAddressToSubscriber = (addr) => {
    // setAddressForSubscriber(subscriber.id, addressId);
    console.log("address id je " + addr.id);
    setSubscriber((prev) => {
      return { ...prev, address: addr };
    })
  }

  const handleRoleChange = (e) => {
    var subsR = subscriberRoles.find(sR => sR.id == e.target.value)
    setSubscriber((prev) => {
      return { ...prev, subscriberRole: subsR };
    })
  }

  return (
    <div className="container">
      <form onSubmit={(e) => handleSubmit(e)}>
        <div className="row">
          <div className="col-sm-3">
            <label htmlFor="firstName">First Name</label>
            <input
              type="text"
              className="form-control"
              name="firstName"
              placeholder="ex. John"
              onChange={handleChange}
            />
          </div>
          <div className="col-sm-3">
            <label htmlFor="lastName">Last Name</label>
            <input
              type="text"
              className="form-control"
              name="lastName"
              placeholder="ex. Tocik"
              onChange={handleChange}
            />
          </div>
          <div className="col-sm-3">
            <label htmlFor="jmbg">JMBG</label>
            <input type="text"
              className="form-control"
              name="jmbg"
              onChange={handleChange} />
          </div>
          <div className="col-sm-3">
            <label htmlFor="date">Birth Date</label>
            <input type="date"
              pattern="yyyy-MM-dd"
              className="form-control"
              name="birth"
              onChange={handleChange} />
          </div>
        </div>
        <div className="row">
          <div className="col-sm-4">
            <label htmlFor="date">Gender</label>
            <select
              className="form-control"
              name="gender"
              onChange={handleChange}
            >
              {genders.map((gender) => (
                <option value={gender} key={gender}>
                  {gender}
                </option>
              ))}
              ;
            </select>
          </div>
          <div className="col-sm-4">
            <label htmlFor="date">Marital status</label>
            <select
              className="form-control"
              name="maritalStatus"
              onChange={handleChange}
            >
              {maritalStatuses.map((maritalStatus) => (
                <option value={maritalStatus} key={maritalStatus}>
                  {maritalStatus}
                </option>
              ))}
              ;
            </select>
          </div>
          <div className="col-sm-4">
            <label htmlFor="date">Subscriber role</label>
            <select
              className="form-control"
              name="subscriberRole"
              onChange={handleRoleChange}
            >
              {subscriberRoles.map((subscriberRole) => (
                <option value={subscriberRole.id} key={subscriberRole.id}>
                  {subscriberRole.name}
                </option>
              ))}
              ;
            </select>
          </div>
          <div className="col-sm-4">
            <label htmlFor="homePhone">Home Phone</label>
            <input
              type="text"
              className="form-control"
              name="homePhone"
              onChange={handleContactInfoChange}
            />
          </div>
          <div className="col-sm-4">
            <label htmlFor="mobilePhone">Mobile Phone</label>
            <input
              type="text"
              className="form-control"
              name="mobilePhone"
              onChange={handleContactInfoChange}
            />
          </div>
          <div className="col-sm-4">
            <label htmlFor="email">Email</label>
            <input
              type="text"
              className="form-control"
              name="email"
              onChange={handleContactInfoChange}
            />
          </div>
        </div>
        <AddressSettingSubs setAddressToSubscriber={setAddressToSubscriber} />

        <button type="submit" className="btn btn-primary">
          Submit
        </button>
      </form >
    </div >
  );
}

export default NewSubscriber;
