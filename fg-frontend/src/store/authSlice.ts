import { createSlice} from "@reduxjs/toolkit";

const authSlice=createSlice({
        name:"auth",
        initialState:
        {
            user:null,
            isLoggedIn:false
        },
        reducers:
        {
            loginSuccess:(state,action)=>
            {
                state.user=action.payload;
                state.isLoggedIn=true;
            }
        }
    }
);

export const {loginSuccess}=authSlice.actions;

export default authSlice.reducer;