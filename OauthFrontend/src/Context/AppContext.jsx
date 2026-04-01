import { createContext, useState } from "react";

export const appContext = createContext(null)

export const AppContextProvider = (props) => {

    const [authData, setAuthData] = useState({
        token: null
    })

    const authFunc = (token) => {
        setAuthData({ token })
    }

    const contextValue = {
        authData,
        authFunc
    }

    return <appContext.Provider value={contextValue}>
        {props.children}
    </appContext.Provider>
}