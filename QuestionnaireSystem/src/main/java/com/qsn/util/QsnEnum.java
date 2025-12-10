package com.qsn.util;


/**
 * Global enumeration class
 */
public enum QsnEnum {
    LOGIN_SUCCESS("Login successful"),
    LOGIN_PASSWORD_ERROR("Password error"),
    LOGIN_USER_UNEXIST_OR_UNAUTHORIZED("Username does not exist or user is not authenticated"),
    TOKEN_IS_EMPTY("You are not logged in yet, please log in"),
    TOKEN_IS_Expired("Your login information has expired, please log in again"),
    REGISTER_SUCCESS("Registration successful"),
    REGISTER_USER_EXIST("This user already exists"),
    PAPER_CREATE_FINISH("The questionnaire has been created"),
    PAPER_EDIT_FINISH("The questionnaire has been edited"),
    PAPER_PUBLIC_SUCCESS("The questionnaire has been successfully published"),
    PAPER_STOP_RECLAIM("Questionnaires have been discontinued"),
    PAPER_DELETE_SUCCESS("Questionnaire deleted successfully"),
    MODEL_CREATE_SUCCESS("Questionnaire template created successfully"),
    PAPER_NO_PUBLISH("The questionnaire was not published and could not be filled out"),
    PAPER_IS_STOP("The questionnaire is closed and cannot be filled out"),
    PAPER_ANSWER_IS_SUBMIT("The answer sheet has been submitted successfully"),
    FILE_OPTION_ERROR("File operation error"),
    FILE_UPLOAD_FORMAT_ERROR("File upload format error"),
    PAPER_HAVE_NO_ANSWER("The questionnaire has not been answered yet"),;
    private String msg;

    QsnEnum(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

}
