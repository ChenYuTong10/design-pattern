package com.example.designpatternhelloworld.adapterpattern;

import com.example.designpatterhelloworld.adapterpattern.AudioPlayer;
import org.junit.jupiter.api.Test;

public class TestAdapterPattern {
    @Test
    public void testAdapterPattern(){
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("mp3", "sound.mp3");
        audioPlayer.play("mp4", "movie.mp4");
        audioPlayer.play("vlc", "video.vlc");
        audioPlayer.play("avi", "audio.avi");
    }
}
