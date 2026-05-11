package com.example.androidportfolio.ui.madlib;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.androidportfolio.databinding.FragmentMadlibsBinding;

import java.util.Random;

public class MadLibsFragment extends Fragment {

    private FragmentMadlibsBinding binding;

    //global cause why not
    private EditText et1, et2, et3, et4, et5, et6, et7, et8;
    private Button st1, st2, st3, random, gen, rtn;
    private TextView stx;
    private LinearLayout menu, story;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        MadLibsViewModel madLibsViewModel =
                new ViewModelProvider(this).get(MadLibsViewModel.class);

        binding = FragmentMadlibsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        //////////// MadLib Code ////////////////
        et1 = binding.Et1; st1 = binding.MadLib1BTN;
        et2 = binding.Et2; st2 = binding.MadLib2BTN;
        et3 = binding.Et3; st3 = binding.MadLib3BTN;
        et4 = binding.Et4; gen = binding.GenBTN;
        et5 = binding.Et5; random = binding.RandomBTN;
        et6 = binding.Et6; menu = binding.MadLibMenu;
        et7 = binding.Et7; story = binding.Story;
        et8 = binding.Et8; rtn = binding.ReturnBTN;

                 stx = binding.StoryTXT;

        st1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear();
                madLib1();
            }
        });

        st2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear();
                madLib2();
            }
        });

        st3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear();
                madLib3();
            }
        });

        random.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random ran = new Random();
                int randy = ran.nextInt(3);
                switch (randy){
                    case 0:
                        madLib1();
                        break;
                    case 1:
                        madLib2();
                        break;
                    case 2:
                        madLib3();
                        break;
                    default:
                        break;
                }
            }
        });
        /////////// End of code ////////////////
        return root;
    }
    private void madLib1(){
        menu.setVisibility(View.GONE);
        story.setVisibility(View.VISIBLE);
        et1.setHint("Adjective");
        et2.setHint("Noun");
        et3.setHint("Pronoun");
        et4.setHint("Adjective");
        et5.setHint("Noun");
        et6.setHint("Verb");
        et7.setHint("Favorite Animal");
        et8.setHint("Adverb");

        gen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stx.setVisibility(View.VISIBLE);
                String a1 = et1.getText().toString();
                String n1 = et2.getText().toString();
                String p1 = et3.getText().toString();
                String a2 = et4.getText().toString();
                String n2 = et5.getText().toString();
                String v1 = et6.getText().toString();
                String An = et7.getText().toString();
                String Av = et8.getText().toString();

                String story = "It was a "+a1+" night when the "+n1+" disappeared. "
                        +p1+" could feel the "+a2+" tension in the air as the "+n2
                        +" began to "+v1+" in the shadows. "
                        +"Suddenly, a "+An+" appeared, its eyes glowing "+Av
                        +" in the darkness. "
                        +p1+" tried to stay calm, but the sound of footsteps grew louder—"
                        +"closer—until everything went silent... except for the heartbeat echoing in the "
                        +n1+".";
                stx.setText(story);
            }
        });

        rtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                story.setVisibility(View.GONE);
                menu.setVisibility(View.VISIBLE);
                clear();
            }
        });
    }

    private void madLib2(){
        menu.setVisibility(View.GONE);
        story.setVisibility(View.VISIBLE);
        et1.setHint("Adjective");
        et2.setHint("Noun");
        et3.setHint("Pronoun");
        et4.setHint("Adjective");
        et5.setHint("Noun");
        et6.setHint("Verb");
        et7.setHint("Favorite Animal");
        et8.setHint("Adverb");

        gen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stx.setVisibility(View.VISIBLE);
                String a1 = et1.getText().toString();
                String n1 = et2.getText().toString();
                String p1 = et3.getText().toString();
                String a2 = et4.getText().toString();
                String n2 = et5.getText().toString();
                String v1 = et6.getText().toString();
                String An = et7.getText().toString();
                String Av = et8.getText().toString();

                String story = "As the " + a1 + " moon rose above the " + n1 + ", "
                        + p1 + " closed their eyes and drifted into a " + a2 + " dream. "
                        + "In the dream, a " + n2 + " began to " + v1 + " softly under the starlight. "
                        + "A gentle " + An + " appeared, moving " + Av + " through the clouds, "
                        + "whispering secrets of faraway worlds. "
                        + p1 + " smiled in their sleep, knowing that in this dream, "
                        + "every wish could come true beneath the " + a1 + " sky.";

                stx.setText(story);
            }
        });

        rtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                story.setVisibility(View.GONE);
                menu.setVisibility(View.VISIBLE);
                clear();
            }
        });
    }

    private void madLib3(){
        menu.setVisibility(View.GONE);
        story.setVisibility(View.VISIBLE);
        et1.setHint("Adjective");
        et2.setHint("Noun");
        et3.setHint("Pronoun");
        et4.setHint("Adjective");
        et5.setHint("Noun");
        et6.setHint("Verb");
        et7.setHint("Favorite Animal");
        et8.setHint("Fanmade(or not) Planet Name");

        gen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stx.setVisibility(View.VISIBLE);
                String AD = et1.getText().toString();
                String n2 = et2.getText().toString();
                String P2 = et3.getText().toString();
                String Ad = et4.getText().toString();
                String n3 = et5.getText().toString();
                String v2 = et6.getText().toString();
                String FA = et7.getText().toString();
                String FN = et8.getText().toString();

                String story = "They called it the " + AD + " ocean that is space. "
                        + "Beyond the last " + n2 + ", " + P2 + " floated among the stars, "
                        + "feeling the pull of the " + Ad + " currents between worlds. "
                        + "Every " + n3 + " seemed to " + v2 + " like waves made of starlight. "
                        + "Out of the glowing void swam a " + FA + ", its form shifting and shining like liquid gravity. "
                        + P2 + " reached out, whispering, 'Take me home, " + FN + ",' "
                        + "and the universe shimmered — endless, vast, and alive — "
                        + "like the " + AD + " sea beneath an alien moon.";

                stx.setText(story);
            }
        });

        rtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                story.setVisibility(View.GONE);
                menu.setVisibility(View.VISIBLE);
                clear();
            }
        });
    }

    private void clear() {
        et1.setText("");
        et2.setText("");
        et3.setText("");
        et4.setText("");
        et5.setText("");
        et6.setText("");
        et7.setText("");
        et8.setText("");
        stx.setText("");
        stx.setVisibility(View.INVISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}