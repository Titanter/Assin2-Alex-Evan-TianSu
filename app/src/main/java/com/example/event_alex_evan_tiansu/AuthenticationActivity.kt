package com.example.event_alex_evan_tiansu

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.SignInButton
import com.google.android.gms.common.api.ApiException
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.database.FirebaseDatabase

/**
 * Documentation that helped a lot with this class
 * https://developers.google.com/identity/sign-in/android/sign-in
 * https://developers.google.com/android/guides/client-auth
 * https://firebase.google.com/docs/auth/android/google-signin
 */
class AuthenticationActivity : AppCompatActivity() {
    private lateinit var signIn : SignInButton
    private lateinit var mAuth : FirebaseAuth
    private lateinit var mGoogleSignInClient : GoogleSignInClient
    private var RC_SIGN_IN = 1

    var mAuthListiner : FirebaseAuth.AuthStateListener = object : FirebaseAuth.AuthStateListener{
        override fun onAuthStateChanged(p0: FirebaseAuth) {
            if(mAuth.currentUser != null){
                Log.i("onAuthStateChanged","Going to CurrentAtivities")
                //startActivity(Intent(this@AuthenticationActivity, MainActivity::class.java))
                startActivity(Intent(this@AuthenticationActivity, CategoryEventsActivity::class.java))
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_authentication)
        setTitle(R.string.auth)

        signIn = findViewById(R.id.signInButton)
        mAuth = FirebaseAuth.getInstance()

        //Code from Google Sign-in Guide on firebase.google.com
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        mGoogleSignInClient = GoogleSignIn.getClient(this,gso)
        signIn.setOnClickListener{
            signIn()
        }

        Log.i("Oncreate","On create finished")
    }

    private fun signIn() {
        val signInIntent = mGoogleSignInClient.signInIntent
        startActivityForResult(signInIntent, RC_SIGN_IN)
    }

    public override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        // Result returned from launching the Intent from GoogleSignInApi.getSignInIntent(...);
        if (requestCode == RC_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                // Google Sign In was successful, authenticate with Firebase
                val account = task.getResult(ApiException::class.java)
                firebaseAuthWithGoogle(account!!)
            }
            catch (e: ApiException) {
                Toast.makeText(this,"An error occured during Authentication " , Toast.LENGTH_LONG).show()
                Log.w("onActivityResult", "Google sign in failed", e)

            }
        }
    }

    public override fun onStart() {
        super.onStart()
        val currentUser = mAuth.currentUser

        val sharedPref = getPreferences(Context.MODE_PRIVATE)
        with(sharedPref.edit()){
            putString("loggedInUserEmail", currentUser!!.email)
            putString("loggedInUserName",currentUser!!.displayName)
            commit()
        }
        mAuth.addAuthStateListener (mAuthListiner)
    }

    private fun firebaseAuthWithGoogle(acct: GoogleSignInAccount) {
        Log.d("firebaseAuthWithGoogle", "firebaseAuthWithGoogle:" + acct.id!!)

        val credential = GoogleAuthProvider.getCredential(acct.idToken, null)
        mAuth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    Log.d("firebaseAuthWithGoogle", "signInWithCredential:success")
                    val user = mAuth.currentUser
                    val sharedPref = getPreferences(Context.MODE_PRIVATE)
                    with(sharedPref.edit()){
                        putString("loggedInUserEmail", user!!.email)
                        putString("loggedInUserName",user!!.displayName)
                        commit()
                    }
                } else {
                    Log.w("firebaseAuthWithGoogle", "signInWithCredential:failure", task.exception)
                    Toast.makeText(this,"Authentication Failed",Toast.LENGTH_LONG).show()
                }
            }
    }
}
//Project public facing name = project-183803383838