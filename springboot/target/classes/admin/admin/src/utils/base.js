const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot5u1z130q/",
            name: "springboot5u1z130q",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot5u1z130q/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "动漫分享平台"
        } 
    }
}
export default base
