package com.DemoBlaze.media;

import com.automation.remarks.video.RecorderFactory;
import com.automation.remarks.video.recorder.IVideoRecorder;
import com.automation.remarks.video.recorder.VideoRecorder;
import com.DemoBlaze.utils.dataReader.PropertyReader;
import com.DemoBlaze.utils.logs.LogsManager;
import ws.schild.jave.Encoder;
import ws.schild.jave.MultimediaObject;
import ws.schild.jave.encode.AudioAttributes;
import ws.schild.jave.encode.EncodingAttributes;
import ws.schild.jave.encode.VideoAttributes;

import java.io.File;

public class ScreenRecordManager {
    public final static String RECORDINGS_PATH = "test-output/video-records/";
    private final static ThreadLocal<IVideoRecorder> recorder = new ThreadLocal<>();

    /**
     * Start recording the screen for the current thread.
     */
    public static void startRecording() {
        if (PropertyReader.getProperty("recordTests").equalsIgnoreCase("true")) {
            try {
                //Ensure the recordings directory exists
                File recordingsDir = new File(RECORDINGS_PATH);
                if (!recordingsDir.exists()) {
                    recordingsDir.mkdirs();
                }
                if (PropertyReader.getProperty("executionType").equalsIgnoreCase("local")) {
                    //configure the recorder to use the custom directory and file name
                    recorder.set(RecorderFactory.getRecorder(VideoRecorder.conf().recorderType()));
                    // Start the recording
                    recorder.get().start();
                    LogsManager.info("Screen recording started for thread: ", Thread.currentThread().getName());
                }
            } catch (Exception e) {
                System.err.println("Failed to start screen recording: " + e.getMessage());
            }
        }
    }

    /**
     * stops screen recording and returns the video as an InputStream
     */
    public static void stopRecording(String testMethodName) {
        try {
            if (recorder.get() != null) {
                //stop the recorder and get the video file
                String videoFilePath = String.valueOf(recorder.get().stopAndSave(testMethodName));
                File videoFile = new File(videoFilePath);

                //log the file path for debugging
                LogsManager.info("Raw screen recording saved at: " + videoFile.getAbsolutePath());

                //convert the video to .mp4 formate
                File mp4File = encodeRecording(videoFile);
                LogsManager.info("Screen recording converted to MP4: " + mp4File.getName());
            }
        } catch (Exception e) {
            LogsManager.error("Failed to stop screen recording: " + e.getMessage());
        } finally {
            recorder.remove();
        }
    }

    /**
     * Converts the recorded video to MP4 format using FFmpeg.
     *
     * @param sourceFile The original video file to convert.
     * @return The converted MP4 file.
     */

    private static File encodeRecording(File sourceFile) {
        File targetFile = new File(RECORDINGS_PATH + sourceFile.getName().replace(".avi", ".mp4"));
        try {
            AudioAttributes audio = new AudioAttributes();
            audio.setCodec("aac"); // Set the audio codec to AAC

            VideoAttributes video = new VideoAttributes();
            video.setCodec("libx264"); // Set the video codec to H.264

            EncodingAttributes encodingAttributes = new EncodingAttributes();
            encodingAttributes.setOutputFormat("mp4"); // Set the output format to MP4
            encodingAttributes.setAudioAttributes(audio);
            encodingAttributes.setVideoAttributes(video);

            //Encode the video
            Encoder encoder = new Encoder();
            encoder.encode(new MultimediaObject(sourceFile), targetFile, encodingAttributes);

            //Delete the original .avi file after conversion
            if (targetFile.exists()) {
                sourceFile.delete();
                LogsManager.info("Original .avi file deleted: " + sourceFile.getName());
            }


        } catch (Exception e) {
            LogsManager.error("Failed to convert screen recording: " + e.getMessage());
        }
        return targetFile;
    }
}