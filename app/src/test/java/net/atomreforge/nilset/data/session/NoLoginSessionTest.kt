package net.atomreforge.nilset.data.session

import net.atomreforge.nilset.const.NoLoginAccount
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Test

class NoLoginSessionTest {
    @Test
    fun `creates guest session without credentials`() {
        val state = NoLoginSession.create()

        assertFalse(state.isLoggedIn)
        assertEquals(true, state.isSpecialMode)
        assertEquals(NoLoginAccount.USERNAME, state.username)
        assertEquals(NoLoginAccount.NICKNAME, state.userInfo?.nickname)
        assertNull(state.accessToken)
        assertNull(state.refreshToken)
    }
}
