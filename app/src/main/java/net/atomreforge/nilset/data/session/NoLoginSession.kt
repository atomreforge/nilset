package net.atomreforge.nilset.data.session

import net.atomreforge.nilset.const.NoLoginAccount

object NoLoginSession {
    fun create(): SessionState = SessionState(
        isLoggedIn = false,
        isSpecialMode = true,
        username = NoLoginAccount.USERNAME,
        userInfo = UserInfo(
            uid = 0L,
            username = NoLoginAccount.USERNAME,
            nickname = NoLoginAccount.NICKNAME,
            role = "guest",
        ),
    )
}
