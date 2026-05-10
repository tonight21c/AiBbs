package egovframework.com.file.web;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.fdl.cryptography.impl.ARIACipher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import nexchal.com.security.StrBase64Util;

@Controller
public class EgovImageBinController
{

	private StrBase64Util cipher = new StrBase64Util();

	private static final Logger logger = LoggerFactory.getLogger(EgovImageBinController.class);

	@RequestMapping(value = "/image/{pathEnc}/{fileNameEnc}/{fileType}")
	public void imagePath(
			@PathVariable("pathEnc") String pathEnc
			, @PathVariable("fileNameEnc") String fileNameEnc
			, @PathVariable("fileType") String fileType
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());

		String pathDec = cipher.decodeFromBase64(pathEnc);
		String fileNameDec = cipher.decodeFromBase64(fileNameEnc);

		logger.info("pathDec : " + pathDec);

		String mimetype = "image/" + fileType;
		response.setContentType(mimetype);

		BufferedInputStream in = null;
		BufferedOutputStream out = null;

		try
		{

			File uFile = new File(pathDec, fileNameDec);
			long fSize = uFile.length();
			if (fSize > 0)
			{
				in = new BufferedInputStream(new FileInputStream(uFile));
				out = new BufferedOutputStream(response.getOutputStream());

				FileCopyUtils.copy(in, out);
				out.flush();
			}

		} catch (IOException ex)
		{

		} finally
		{
			if (in != null)
			{
				try
				{
					in.close();
				} catch (IOException ignore)
				{

				}
			}
			if (out != null)
			{
				try
				{
					out.close();
				} catch (IOException ignore)
				{

				}
			}
		}

	}
}
