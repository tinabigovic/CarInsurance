import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap/dist/js/bootstrap.bundle.min";
import React, { useState, useEffect } from "react";
import { getSubscribers, getSearchedSubscribers } from "../services/SubscriberService";
import AddingSubscriberProps from "./interfaces/AddingSubscriberProps.ts";
import Pagination from "./Pagination";

function AddingSubscriber(props: AddingSubscriberProps) {
  const [subscribers, setSubscribers] = useState([]);
  const [currentPage, setCurrentPage] = useState(1);
  const [postsPerPage, setPostsPerPage] = useState(8);

  const lastPostIndex = currentPage * postsPerPage;
  const firstPostIndex = lastPostIndex - postsPerPage;
  const currentPosts = subscribers.slice(firstPostIndex, lastPostIndex);


  useEffect(() => {
    getSubscribers().then((response) => {
      setSubscribers(response.data);
    });
  }, []);


  const [searchText, setSearchText] = useState("");
  const [selectedSubscriberId, setselectedSubscriberId] = useState(-1);

  const chooseSubscriber = (subscriberId) => {
    setselectedSubscriberId(subscriberId);
    props.setSubscriberToProposal(subscriberId);
  };

  const searchSubscribers = (e) => {
    e.preventDefault();
    console.log(searchText);
    // poziva metod iz servisa da BE vrati odgovarajuce subscribere
    getSearchedSubscribers(searchText).then((response) => {
      setSubscribers(response);
    });
  }

  return (
    <div>
      <br />
      <form onSubmit={(e) => searchSubscribers(e)}>
        <div className="input-group">
          <div className="form-outline">
            <input type="search" id="form1" className="form-control" onChange={(e) => { setSearchText(e.target.value) }}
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
          {currentPosts.map((subscriber) => (
            <tr key={subscriber.id}
              style={{ backgroundColor: selectedSubscriberId === subscriber.id ? '#cba6b7' : null }}>
              <td> {subscriber.firstName}</td>
              <td> {subscriber.lastName}</td>
              <td> {subscriber.birth}</td>
              <td> {subscriber.jmbg}</td>
              <td>
                <button className="btn btn-outline-primary"
                  onClick={() => { chooseSubscriber(subscriber.id) }}>Add to proposal</button></td>
            </tr>
          ))}
        </tbody>
      </table>
      <Pagination totalPosts={subscribers.length} postsPerPage={postsPerPage} setCurrentPage={setCurrentPage} />
    </div >
  );
}

export default AddingSubscriber;
