import React, {useEffect, useState} from "react";
import CollectionObjectsDataGrid from "./ObjectsTable.tsx";
import {
    Box,
    Button,
    ButtonGroup,
     MenuItem, Select,
    TextField,
} from "@mui/material";
import {ThemeProvider, createTheme} from '@mui/material/styles';
import LocationOnIcon from "@mui/icons-material/LocationOn";
import { PieChart as PieChartIcon } from "@mui/icons-material";


import axiosInstance from "../axiosConfig.ts";
import Notification from "./reusable/Notification.tsx";
import CustomAppBar from "./reusable/CustomAppBar.tsx";
import { Visibility as VisibilityIcon, Search as SearchIcon, FormatColorFill as FormatColorFillIcon } from "@mui/icons-material";

import {Location, Coordinates, Color, RowData, Country} from "../interfaces.ts";

const darkTheme = createTheme({
    palette: {
        mode: 'light',
    },
});



const MainScreen: React.FC = () => {
    //настройки параметров в модальном окне ввода значений
    const [intModalValue, setIntModalValue] = useState<string>('');
    const [validationError, setValidationError] = useState(true);
    const [successRequest, setSuccessRequest] = useState(false)
    const [responseText, setResponseText] = useState<string>('')
    const [helperText, setHelperText] = useState('');
    const [isInformationalMessage, setIsInformationalMessage] = useState(false)
    const [requestError, setRequestError] = useState(false)
    const [selectedAxis, setSelectedAxis] = useState<string>("x"); // Mặc định là x
    const [eyeColorPercentage, setEyeColorPercentage] = useState<Record<string, number>>({});


    const [searchPrefix, setSearchPrefix] = useState<string>("");
    const [selectedHairColor, setSelectedHairColor] = useState<string>("");
    const [selectedLocation, setSelectedLocation] = useState<string>("");

    const [person, setPerson] = useState<RowData[]>([]);
    // const [selectedPersonId, setSelectedPersonId] = useState<number | undefined>()

    const [openIndex, setOpenIndex] = useState<number>()


    const defaultResponseErrorMessage = 'Request error, something went wrong...(('

    const fetchGroups = () => {
        axiosInstance.get('api/person', {
        })
            .then((response) => {
                const rowData: RowData[] = response.data.map((item: any) => ({
                    id: item.id,
                    name: item.name,
                    coordinates: item.coordinates as Coordinates,
                    creationDate: new Date(item.creationDate), // преобразование строки в объект Date
                    eyeColor: item.color as Color,
                    hairColor: item.color as Color,
                    location: item.location as Location,
                    height: item.height,
                    birthday: new Date(item.birthday),
                    nationality: item.nationality as Country,
                    createdBy: item.createdBy,
                }));

                setPerson(rowData)
            })
    }

    useEffect(() => {
        fetchGroups()
    }, []);

    // const handleSpecialButtonClick = (index: number) => {
    //     setOpenIndex(index)
    // }

    const handleGetEyeColorPercentage = () => {
        axiosInstance.get("/api/special/eye-color-percentage")
            .then(response => {
                setSuccessRequest(true);
                setResponseText(JSON.stringify(response.data));
                setEyeColorPercentage(response.data);
            })
            .catch(() => setRequestError(true));
    };


    const handleGetPersonWithMaxLocation = async () => {
        try {
            // Gọi API để lấy người có Location lớn nhất mà không cần axis
            const response = await axiosInstance.get('/api/special/max-location');

            if (response.data) {
                setSuccessRequest(true);
                setResponseText(`Person with max location: ${JSON.stringify(response.data)}`);
            } else {
                setSuccessRequest(false);
                setResponseText("Error fetching data.");
            }
        } catch (error) {
            setSuccessRequest(false);
            setResponseText(`Error: ${error.message}`);
        }
    };




    const handleSpecialActionButtonClick = (actionIndex: number) => {
        switch (actionIndex) {
            case 0:
                // Nhóm các Person theo màu mắt
                axiosInstance.get("/api/special/group-by-eye-color")
                    .then(response => {
                        setSuccessRequest(true);
                        setResponseText(JSON.stringify(response.data));
                    })
                    .catch(() =>{
                        setRequestError(true)
                        setResponseText(defaultResponseErrorMessage)
                    }
                    );
                break;

            case 1:
                // Tìm kiếm Person theo tiền tố của tên
                axiosInstance.get(`/api/special/name-starts-with?prefix=${searchPrefix}`)
                    .then(response => {
                        setSuccessRequest(true);
                        setResponseText(JSON.stringify(response.data));
                    })
                    .catch(() => {
                        setRequestError(true)
                        setResponseText(defaultResponseErrorMessage)
                    });
                break;

            case 2:
                // Đếm số Person có màu tóc nhất định trong một location cụ thể
                axiosInstance.get(`/api/special/hair-color-in-location`, { params: {
                        hairColor: selectedHairColor,
                        locationName: selectedLocation
                    }})
                    .then(response => {
                        setSuccessRequest(true);
                        setResponseText(`Count: ${response.data}`);
                        setIsInformationalMessage(false)

                    })
                    .catch(() => {
                        setRequestError(true)
                        setResponseText(defaultResponseErrorMessage)
                    });
                break;

            default:
                setOpenIndex(0);
        }
    };


    const handleNotificationCLose = () => {
        setSuccessRequest(false)
        setRequestError(false)
    }



    // const handlePersonSelection = (event: SelectChangeEvent) => {
    //     setSelectedPersonId(Number(event.target.value));
    // };


    const validateIntModalValue = (value: string) => {
        if (parseInt(value) < 0 || !Number.isInteger(+value) || value.length === 0) {
            setValidationError(true);
            setHelperText('Value must be a positive integer!');
        } else {
            setValidationError(false);
            setHelperText('');
        }
    };

    // Обработка изменения значения в поле
    const handleIntModalValueChange = (event: React.ChangeEvent<HTMLInputElement>) => {
        const inputValue = event.target.value;
        setIntModalValue(inputValue);
        validateIntModalValue(inputValue); // Валидируем при каждом изменении
    };



    return (
        <Box sx={{ flexGrow: 1, minWidth: '100vw' }}>
            <CustomAppBar />

            <ThemeProvider theme={darkTheme}>

                <CollectionObjectsDataGrid />

                {/* 🔹 Các nút thực hiện hành động đặc biệt */}
                <ButtonGroup size="large" aria-label="Large button group" sx={{ marginTop: 6, width: '90%' }}>

                    {/* Nhóm Person theo màu mắt */}
                    <Button onClick={() => handleSpecialActionButtonClick(0)} variant="contained" color="primary">
                        <VisibilityIcon sx={{ marginRight: 1 }} /> Group by Eye Color
                    </Button>

                    {/* Tìm kiếm Person theo tiền tố tên */}
                    <Button onClick={() => handleSpecialActionButtonClick(1)} variant="contained" color="secondary">
                        <SearchIcon sx={{ marginRight: 1 }} /> Search Person by Name
                    </Button>

                    {/* Đếm số Person có màu tóc trong một Location */}
                    <Button onClick={() => handleSpecialActionButtonClick(2)} variant="contained" color="success">
                        <FormatColorFillIcon sx={{ marginRight: 1 }} /> Count Hair Color in Location
                    </Button>

                    <Button onClick={handleGetPersonWithMaxLocation} variant="contained" color="warning">
                        <LocationOnIcon sx={{ marginRight: 1 }} /> Get Person with Max Location
                    </Button>


                    <Button onClick={handleGetEyeColorPercentage} variant="contained" color="info">
                        <PieChartIcon sx={{ marginRight: 1 }} /> Eye Color Percentage
                    </Button>


                </ButtonGroup>

                {/* 🔹 Form nhập dữ liệu để tìm kiếm hoặc lọc */}
                <TextField
                    label="Name Prefix"
                    value={searchPrefix}
                    onChange={(e) => setSearchPrefix(e.target.value)}
                    sx={{ marginTop: 2, width: '50%' }}
                />

                <TextField
                    label="Location"
                    value={selectedLocation}
                    onChange={(e) => setSelectedLocation(e.target.value)}
                    sx={{ marginTop: 2, width: '50%' }}
                />



                <Select
                    value={selectedHairColor}
                    onChange={(e) => setSelectedHairColor(e.target.value)}
                    displayEmpty
                    sx={{ marginTop: 2, width: '50%' }}
                >
                    <MenuItem value="" disabled>Select Hair Color</MenuItem>
                    <MenuItem value="GREEN">Green</MenuItem>
                    <MenuItem value="BLUE">Blue</MenuItem>
                    <MenuItem value="BROWN">Brown</MenuItem>
                </Select>
                {Object.entries(eyeColorPercentage).length > 0 && (
                    <Box sx={{ marginTop: 3 }}>
                        <h3>Eye Color Distribution</h3>
                        <ul>
                            {Object.entries(eyeColorPercentage).map(([color, percent]) => (
                                <li key={color}>{color}: {percent.toFixed(2)}%</li>
                            ))}
                        </ul>
                    </Box>
                )}


                {/* 🔹 Notification khi có phản hồi từ API */}
                <Notification
                    onNotificationClose={handleNotificationCLose}
                    openCondition={successRequest}
                    responseText={responseText}
                    severity={isInformationalMessage ? 'info' : 'success'}
                />

                <Notification
                    onNotificationClose={handleNotificationCLose}
                    openCondition={requestError}
                    responseText={responseText}
                    severity="error"
                />

            </ThemeProvider>
        </Box>
    );

}

export default MainScreen