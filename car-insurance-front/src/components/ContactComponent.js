function ContactComponent() {
    return (
        <div>
            <div className="mb-3">
                <label htmlFor="homePhone">Home Phone</label>
                <input
                    type="text"
                    className="form-control"
                    id="homePhone"
                />
            </div>
            <div className="mb-3">
                <label htmlFor="mobilePhone">Mobile Phone</label>
                <input
                    type="text"
                    className="form-control"
                    id="mobilePhone"
                />
            </div>
            <div className="mb-3">
                <label htmlFor="email">Email</label>
                <input
                    type="text"
                    className="form-control"
                    id="email"
                />
            </div>
        </div>
    )
}
export default ContactComponent;