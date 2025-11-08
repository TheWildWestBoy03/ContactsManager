package com.example.contactsmanager;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.os.Debug;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.contactsmanager.utils.Constants;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button showHiddenInfo = findViewById(R.id.btnShowAdditional);
        Button cancelButton = findViewById(R.id.cancelButton);
        Button saveButton = findViewById(R.id.saveButton);

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onDestroy();
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ContactsContract.Intents.Insert.ACTION);
                intent.setType(ContactsContract.RawContacts.CONTENT_TYPE);

                if (findViewById(R.id.edit_name) != null) {
                    EditText editName = findViewById(R.id.edit_name);
                    intent.putExtra(ContactsContract.Intents.Insert.NAME, editName.getText().toString());
                }

                if (findViewById(R.id.edit_phone_number) != null) {
                    EditText editPhoneNumber = findViewById(R.id.edit_phone_number);
                    intent.putExtra(ContactsContract.Intents.Insert.PHONE,
                            editPhoneNumber.getText().toString());
                }

                if (findViewById(R.id.edit_email) != null) {
                    EditText editEmail = findViewById(R.id.edit_email);
                    intent.putExtra(ContactsContract.Intents.Insert.EMAIL, editEmail.getText().toString());
                }

                if (findViewById(R.id.edit_address) != null) {
                    EditText editEmail = findViewById(R.id.edit_address);
                    intent.putExtra(ContactsContract.Intents.Insert.POSTAL, editEmail.getText().toString());
                }

                if (findViewById(R.id.edit_job_title) != null) {
                    EditText editEmail = findViewById(R.id.edit_job_title);
                    intent.putExtra(ContactsContract.Intents.Insert.JOB_TITLE, editEmail.getText().toString());
                }

                if (findViewById(R.id.edit_company) != null) {
                    EditText editEmail = findViewById(R.id.edit_company);
                    intent.putExtra(ContactsContract.Intents.Insert.COMPANY, editEmail.getText().toString());
                }

                ArrayList<ContentValues> contactData = new ArrayList<>();

                if (findViewById(R.id.edit_website) != null) {
                    EditText editWebsite = findViewById(R.id.edit_website);
                    ContentValues websiteRow = new ContentValues();
                    websiteRow.put(ContactsContract.Data.MIMETYPE, ContactsContract.CommonDataKinds.Website.CONTENT_ITEM_TYPE);
                    websiteRow.put(ContactsContract.CommonDataKinds.Website.URL, editWebsite.getText().toString());
                    contactData.add(websiteRow);
                }

                if (findViewById(R.id.edit_IM) != null) {
                    EditText editIM = findViewById(R.id.edit_IM);
                    ContentValues imRow = new ContentValues();

                    imRow.put(ContactsContract.Data.MIMETYPE, ContactsContract.CommonDataKinds.Im.CONTENT_ITEM_TYPE);
                    imRow.put(ContactsContract.CommonDataKinds.Im.DATA, editIM.getText().toString());
                    contactData.add(imRow);
                }

                intent.putParcelableArrayListExtra(ContactsContract.Intents.Insert.DATA, contactData);

                startActivityForResult(intent, Constants.CONTACTS_MANAGER_REQUEST_CODE);
            }
        });

        showHiddenInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LinearLayout secondLayout = findViewById(R.id.secondLayout);
                if (secondLayout.getVisibility() == View.VISIBLE) {
                    showHiddenInfo.setText(R.string.show_additional);
                    secondLayout.setVisibility(View.GONE);
                } else {
                    showHiddenInfo.setText(R.string.hide_additional);
                    secondLayout.setVisibility(View.VISIBLE);
                }
            }
        });

        Intent intent = getIntent();
        if (intent != null) {
            String phone = intent.getStringExtra("com.example.contactsmanager.PHONE_NUMBER_KEY");
            if (phone != null) {
                EditText phoneEditText = findViewById(R.id.edit_phone_number);
                if (phoneEditText != null) {
                    phoneEditText.setText(phone);
                } else {
                    Toast.makeText(this, getResources().getString(R.string.phone_error), Toast.LENGTH_LONG).show();
                }
            } else {
                Toast.makeText(this, getResources().getString(R.string.phone_error), Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(this, getResources().getString(R.string.phone_error), Toast.LENGTH_LONG).show();
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        if (requestCode == Constants.CONTACTS_MANAGER_REQUEST_CODE) {
            setResult(resultCode, new Intent());
            finish();
        }
    }
}