package com.week5.SecurityApp.SecurityApplication.entities.enums;


//Week6
public enum Permission {

    POST_VIEW,
    POST_CREATE,
    POST_UPDATE,
    POST_DELETE,

    USER_VIEW,
    USER_CREATE,
    USER_UPDATE,
    USER_DELETE

}

// we can create more permission as well attach some post like that any kind of action we want to perform we create permission for that and attach that permission to  some role , and that role only allow to perform that particular action
//authorities are the top level umbrella in that role and permission comes, and if you  want to give role as authorities then you have to add the ROLE_ as the prefix , and for permission no need to give any prefix
