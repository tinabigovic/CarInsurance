import React from "react";

const Pagination = ({ totalPosts, postsPerPage, setCurrentPage }) => {
    let pages = [];

    for (let i = 1; i <= Math.ceil(totalPosts / postsPerPage); i++) {
        pages.push(i);
    }

    return (
        <div align="center">{
            pages.map((page, index) => {
                return <button type="button" className="btn btn-outline-primary"
                    key={index} onClick={() => setCurrentPage(page)}>{page}</button>
            })
        }
        </div >
    )
}

export default Pagination;