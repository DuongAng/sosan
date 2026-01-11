import {
    Box,
    Button,
    Dialog,
    DialogContent,
    DialogTitle, FormControl,
    InputLabel,
    MenuItem,
    Select, SelectChangeEvent, Stack,
    TextField,
    Typography
} from "@mui/material";
import React, {useEffect, useState} from "react";
import {
    Coordinates,
    RowData,
    Color, Country, Location
} from "../../interfaces.ts";
import axiosInstance from "../../axiosConfig.ts";
import Notification from "./Notification.tsx";
import {LocalizationProvider, DatePicker} from '@mui/x-date-pickers';
import {AdapterDayjs} from '@mui/x-date-pickers/AdapterDayjs';
import dayjs, {Dayjs} from "dayjs";


interface ModalProps {
    modalOpen: boolean;
    onModalCLose: () => void;
    chosenObject?: RowData | undefined,
    isNewPerson: boolean;
    onSendError: () => void;
    readonlyForCurrentUser: boolean
}


const ObjectControlModal: React.FC<ModalProps> = ({
                                                      modalOpen,
                                                      onModalCLose,
                                                      chosenObject,
                                                      isNewPerson,
                                                      onSendError,
                                                      readonlyForCurrentUser
                                                  }) => {

    const [name, setName] = useState<string | undefined>(chosenObject?.name);

    const [coordinates, setCoordinates] = useState<Coordinates | undefined>(chosenObject?.coordinates);

    const [eyeColor, setEyeColor] = useState<Color | undefined>(chosenObject?.eyeColor);

    const [hairColor, setHairColor] = useState<Color | undefined>(chosenObject?.hairColor);

    const [location, setLocation] = useState<Location | undefined>(chosenObject?.location);

    const [height, setHeight] = useState<number | undefined>(chosenObject?.height)

    const [birthday, setBirthday] = useState<Dayjs | null | undefined>(chosenObject?.birthday);

    const [nationality, setNationality] = useState<Country | undefined>(chosenObject?.nationality);

    const [requestError, setRequestError] = useState<boolean>(false)

    const [existingCoordinates, setExistingCoordinates] = useState<Coordinates[]>([])

    const [existingLocations, setExistingLocations] = useState<Location[]>([])


    const [errors, setErrors] = useState<{ stringError?: string; numberError?: string; }>({});


    useEffect(() => {
        axiosInstance.get('api/coordinates')
            .then((response) => {
                setExistingCoordinates(response.data)
            })
            .catch(() => setRequestError(true))


        axiosInstance.get('api/locations')
            .then((response) => {
                setExistingLocations(response.data)
            })
            .catch(() => {
                setRequestError(true)
                setExistingLocations([])
            })
        setExistingLocations([])
    }, []);

    const handleClose = () => {
        setErrors((prevErrors) => ({
            ...prevErrors,
            numberError: undefined,
            stringError: undefined,
        }));
        onModalCLose()
    }

    const handleNotificationClose = () => {
        setRequestError(false)
    }

    const handleObjectFormSubmit = async (event: React.FormEvent) => {
        event.preventDefault()

        const requestData = {
            "name": name,
            "coordinates": {
                "x": coordinates?.x,
                "y": coordinates?.y,
            },
            "eyeColor": eyeColor,
            "hairColor": hairColor,
            "location": location
                ?{
                    "x": location?.x,
                    "y": location?.y,
                    "z": location?.z,
                    "name": location?.name,
                }
                : null,

            "height": height,
            "birthday": dayjs(birthday).toISOString(),
            "nationality": nationality,
        }


        if (isNewPerson) {
            await axiosInstance.post('api/person', requestData)
                .catch(() => {
                    onSendError();
                });
        } else {
            await axiosInstance.put(`api/person/${chosenObject?.id}`, requestData)
                .catch(() => {
                    onSendError();
                });
        }


        setErrors((prevErrors) => ({
            ...prevErrors,
            numberError: undefined,
            stringError: undefined,
        }));
        onModalCLose()
    }


    const handleNameChange = (event: React.ChangeEvent<HTMLInputElement>) => {
        const newName = event.target.value
        setName(newName);

        if (newName.trim().length < 1) {
            setErrors((prevErrors) => ({
                ...prevErrors,
                stringError: "Name can't be empty!",
            }));
        } else {
            setErrors((prevErrors) => ({...prevErrors, stringError: undefined}));
        }
    }

    const handleCoordinatesChange = (field: keyof Coordinates, value: number) => {
        // @ts-ignore
        setCoordinates((prev) => ({
            ...prev,
            [field]: value,
        }));
    }


    const handleEyeColorChange = (event: SelectChangeEvent) => {
        setEyeColor(event.target.value as Color)
    }

    const handleHairColorChange = (event: SelectChangeEvent) => {
        setHairColor(event.target.value as Color)
    }

    const handleNationalityChange = (event: SelectChangeEvent) => {
        setNationality(event.target.value as Country)
    }


    const handleLocationChange = (field: keyof Location, value: any) => {
        // @ts-ignore
        setLocation((prev) => ({
            ...prev,
            [field]: value,
        }));
    };

    const handleHeightChange = (event: React.ChangeEvent<HTMLInputElement>) => {
        setHeight(Number(event.target.value));
    }

    const handleBirthdayChange = (newDate: Dayjs | null ) => {
        setBirthday(newDate)
    }



    return (
        <Dialog open={modalOpen} onClose={handleClose} sx={{'& .MuiDialog-paper': {width: '600px', maxWidth: 'none'}}}>
            {!isNewPerson && <DialogTitle>Edit
                person {chosenObject?.name} {readonlyForCurrentUser ? '(readonly access)' : ''}</DialogTitle>}
            {isNewPerson && <DialogTitle>Create new person</DialogTitle>}

            <DialogContent>
                <Box
                    sx={{display: 'flex', flexDirection: 'column', gap: '20px'}}
                    component="form"
                    onSubmit={handleObjectFormSubmit}
                >
                    {!isNewPerson && <TextField
                        label="Id"
                        disabled
                        defaultValue={isNewPerson ? undefined : chosenObject?.id}
                        sx={{marginTop: '5px'}}
                    ></TextField>}


                    <TextField
                        label="Name"
                        required
                        defaultValue={isNewPerson ? undefined : chosenObject?.name}
                        onChange={handleNameChange}
                        error={!!errors.stringError}
                        helperText={errors.stringError}
                        disabled={readonlyForCurrentUser}
                        sx={{marginTop: '5px'}}
                    ></TextField>

                    <Box sx={{display: 'flex', flexDirection: 'column'}}>
                        <Typography sx={{marginBottom: '10px'}}>
                            Coordinates
                        </Typography>

                        <FormControl>
                            <Box sx={{display: 'flex', flexDirection: 'row', gap: '5px'}}>
                                <TextField
                                    label="X"
                                    type="number"
                                    defaultValue={isNewPerson ? undefined : chosenObject?.coordinates.x}
                                    sx={{ marginRight: '5px' }}
                                    onChange={(e) => handleCoordinatesChange('x', parseFloat(e.target.value) || 0)} // Используем parseFloat
                                    required
                                    disabled={readonlyForCurrentUser}
                                    inputProps={{
                                        step: "any", // Позволяет вводить дробные значения в поле
                                    }}
                                />

                                <TextField
                                    label="Y"
                                    type="number"
                                    defaultValue={isNewPerson ? undefined : chosenObject?.coordinates.y}
                                    onChange={(e) => handleCoordinatesChange('y', Number(e.target.value))}
                                    required
                                    disabled={readonlyForCurrentUser}
                                ></TextField>
                            </Box>
                        </FormControl>

                    </Box>

                    {!isNewPerson && <TextField
                        disabled
                        label="Creation date"
                        defaultValue={isNewPerson ? undefined : chosenObject?.creationDate.toLocaleString()}
                    ></TextField>}


                    <InputLabel>Eye Color</InputLabel>
                    <Select
                        defaultValue={isNewPerson ? undefined : chosenObject?.eyeColor}
                        label="Color"
                        variant="standard"
                        required
                        disabled={readonlyForCurrentUser}
                        onChange={handleEyeColorChange}
                    >
                        {Object.values(Color).map((form, index) => (
                            <MenuItem value={form} key={index}>
                                {form}
                            </MenuItem>
                        ))}
                    </Select>

                    <InputLabel>Hair Color</InputLabel>
                    <Select
                        defaultValue={isNewPerson ? undefined : chosenObject?.hairColor}
                        label="Color"
                        variant="standard"
                        required
                        disabled={readonlyForCurrentUser}
                        onChange={handleHairColorChange}
                    >
                        {Object.values(Color).map((form, index) => (
                            <MenuItem value={form} key={index}>
                                {form}
                            </MenuItem>
                        ))}
                    </Select>


                    <Stack direction="row" spacing={1} sx={{alignItems: 'center'}}>
                    <Typography>Location information</Typography>
                    </Stack>
                    { <Box className="form-box-container">
                        <TextField
                            label="X"
                            type="number"
                            defaultValue={isNewPerson ? undefined : chosenObject?.location.x}
                            onChange={(e) => handleLocationChange('x', Number(e.target.value))}
                            required
                            disabled={readonlyForCurrentUser}
                        ></TextField>

                        <TextField
                            label="Y"
                            type="number"
                            defaultValue={isNewPerson ? undefined : chosenObject?.location.y}
                            onChange={(e) => handleLocationChange('y', Number(e.target.value))}
                            required
                            disabled={readonlyForCurrentUser}
                        ></TextField>

                        <TextField
                            label="Z"
                            type="number"
                            defaultValue={isNewPerson ? undefined : chosenObject?.location.z}
                            onChange={(e) => handleLocationChange('z', Number(e.target.value))}
                            required
                            disabled={readonlyForCurrentUser}
                        ></TextField>

                        <TextField
                            label="Name"
                            required
                            defaultValue={isNewPerson ? undefined : chosenObject?.location.name}
                            onChange={(e) => handleLocationChange('name', e.target.value)}
                            disabled={readonlyForCurrentUser}
                        ></TextField>
                    </Box>
                    }

                    <TextField
                        label="Height"
                        type="number"
                        required
                        defaultValue={isNewPerson ? undefined : chosenObject?.height}
                        onChange={handleHeightChange}
                        error={!!errors.numberError}
                        helperText={errors.numberError}
                        disabled={readonlyForCurrentUser}
                    ></TextField>

                    <LocalizationProvider dateAdapter={AdapterDayjs}>
                        <DatePicker
                            label="Birthday"
                            defaultValue={isNewPerson ? null : dayjs(birthday)}
                            onChange={handleBirthdayChange}
                            //@ts-ignore
                            renderInput={(params) => <TextField {...params} />}
                            required
                        />
                    </LocalizationProvider>


                    <InputLabel> Nationality </InputLabel>
                    <Select
                        defaultValue={isNewPerson ? undefined : chosenObject?.nationality}
                        label="Country"
                        variant="standard"
                        required
                        disabled={readonlyForCurrentUser}
                        onChange={handleNationalityChange}
                    >
                        {Object.values(Country).map((form, index) => (
                            <MenuItem value={form} key={index}>
                                {form}
                            </MenuItem>
                        ))}
                    </Select>




                    <Box sx={{display: "flex", justifyContent: "space-between"}}>
                        <Button onClick={handleClose} color="error" variant="outlined">
                            Cancel
                        </Button>
                        <Button
                            color="primary"
                            variant="contained"
                            type="submit"
                            disabled={readonlyForCurrentUser ||
                                !!errors.stringError ||
                                !!errors.numberError}>
                            {isNewPerson ? 'Create' : 'Update'}
                        </Button>
                    </Box>


                </Box>


            </DialogContent>

            <Notification openCondition={requestError} onNotificationClose={handleNotificationClose} severity="error"
                          responseText="Error while fetching existing related objects"/>
        </Dialog>


    )
}

export default ObjectControlModal;