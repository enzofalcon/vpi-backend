export class ChangePass {

    password: string;
    confirmPass: string;
    tokenPassword: string;

    constructor(password: string,confirmPass: string, tokenPassword: string ){
        this.password = password;
        this.confirmPass = confirmPass;
        this.tokenPassword = tokenPassword;
    }
}
